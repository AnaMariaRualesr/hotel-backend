import { useState } from "react";
import { createReservation } from "../api/hotelApi";

export default function ReservationForm({ room, checkIn, checkOut, onSuccess }) {
    const [guestName, setGuestName] = useState("");
    const [guestEmail, setGuestEmail] = useState("");
    const [guestDocument, setGuestDocument] = useState("");
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const handleSubmit = async () => {
        if (!guestName || !guestEmail || !guestDocument) {
            setError("Por favor completa todos los campos.");
            return;
        }
        setError("");
        setLoading(true);
        try {
            const data = await createReservation({
                roomId: room.roomId,
                guestName,
                guestEmail,
                guestDocument,
                checkInDate: checkIn,
                checkOutDate: checkOut,
            });
            onSuccess(data);
        } catch {
            setError("Error al crear la reserva. Intenta de nuevo.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div style={styles.container}>
            <h2 style={styles.title}>📋 Datos del Huésped</h2>
            <p style={styles.info}>Habitación {room.roomNumber} — Total: <strong>${room.totalPrice.toFixed(2)}</strong></p>
            <div style={styles.form}>
                <div style={styles.field}>
                    <label style={styles.label}>Nombre completo</label>
                    <input value={guestName} onChange={(e) => setGuestName(e.target.value)} style={styles.input} placeholder="Juan Pérez" />
                </div>
                <div style={styles.field}>
                    <label style={styles.label}>Correo electrónico</label>
                    <input value={guestEmail} onChange={(e) => setGuestEmail(e.target.value)} style={styles.input} placeholder="juan@email.com" type="email" />
                </div>
                <div style={styles.field}>
                    <label style={styles.label}>Documento de identidad</label>
                    <input value={guestDocument} onChange={(e) => setGuestDocument(e.target.value)} style={styles.input} placeholder="123456789" />
                </div>
            </div>
            {error && <p style={styles.error}>{error}</p>}
            <div style={styles.buttons}>
                <button onClick={handleSubmit} style={styles.button} disabled={loading}>
                    {loading ? "Creando reserva..." : "Confirmar Reserva"}
                </button>
            </div>
        </div>
    );
}

const styles = {
    container: { background: "#fff", borderRadius: 12, padding: 24, boxShadow: "0 2px 12px rgba(0,0,0,0.1)" },
    title: { color: "#1a1a2e", marginBottom: 8 },
    info: { color: "#555", marginBottom: 20 },
    form: { display: "flex", flexDirection: "column", gap: 16 },
    field: { display: "flex", flexDirection: "column", gap: 6 },
    label: { fontWeight: 600, color: "#555", fontSize: 14 },
    input: { padding: "10px 14px", borderRadius: 8, border: "1px solid #ddd", fontSize: 14 },
    error: { color: "red", marginTop: 10 },
    buttons: { marginTop: 20 },
    button: { padding: "12px 32px", background: "#4f46e5", color: "#fff", border: "none", borderRadius: 8, fontWeight: 700, cursor: "pointer", fontSize: 15 }
};