import { useState } from "react";
import { addService, doCheckIn, doCheckOut } from "../api/hotelApi";
import InvoiceView from "./InvoiceView";

export default function ReservationPanel({ reservation }) {
    const [current, setCurrent] = useState(reservation);
    const [digitalKey, setDigitalKey] = useState(null);
    const [invoice, setInvoice] = useState(null);
    const [loading, setLoading] = useState("");
    const [error, setError] = useState("");

    const serviceLabels = { SPA: "Spa ($50)", BREAKFAST: "Desayuno ($15/noche)", TRANSFER: "Traslado ($30)" };
    const statusLabels = { CONFIRMED: "✅ Confirmada", CHECKED_IN: "🟢 En Hotel", CHECKED_OUT: "🔴 Finalizada" };

    const handleAddService = async (serviceType) => {
        setLoading(serviceType);
        setError("");
        try {
            const updated = await addService(current.reservationId, serviceType);
            setCurrent(updated);
        } catch {
            setError("Error al agregar servicio.");
        } finally {
            setLoading("");
        }
    };

    const handleCheckIn = async () => {
        setLoading("checkin");
        setError("");
        try {
            const key = await doCheckIn(current.reservationId);
            setDigitalKey(key);
            setCurrent({ ...current, status: "CHECKED_IN" });
        } catch {
            setError("Error al realizar check-in.");
        } finally {
            setLoading("");
        }
    };

    const handleCheckOut = async () => {
        setLoading("checkout");
        setError("");
        try {
            const inv = await doCheckOut(current.reservationId);
            setInvoice(inv);
            setCurrent({ ...current, status: "CHECKED_OUT" });
        } catch {
            setError("Error al realizar check-out.");
        } finally {
            setLoading("");
        }
    };

    if (invoice) return <InvoiceView invoice={invoice} />;

    return (
        <div style={styles.container}>
            <h2 style={styles.title}>🗂️ Panel de Reserva</h2>
            <div style={styles.info}>
                <p><strong>Código:</strong> {current.reservationId}</p>
                <p><strong>Huésped:</strong> {current.guestName}</p>
                <p><strong>Habitación:</strong> {current.roomNumber}</p>
                <p><strong>Entrada:</strong> {current.checkInDate} | <strong>Salida:</strong> {current.checkOutDate}</p>
                <p><strong>Estado:</strong> {statusLabels[current.status]}</p>
                <p><strong>Total habitación:</strong> ${current.totalPrice?.toFixed(2)}</p>
            </div>

            {digitalKey && (
                <div style={styles.keyBox}>
                    🔑 <strong>Llave digital:</strong> {digitalKey}
                </div>
            )}

            {current.services?.length > 0 && (
                <div style={styles.services}>
                    <strong>Servicios agregados:</strong>
                    <ul>{current.services.map((s, i) => <li key={i}>{s}</li>)}</ul>
                </div>
            )}

            {error && <p style={styles.error}>{error}</p>}

            {current.status === "CONFIRMED" && (
                <div style={styles.section}>
                    <h3>Agregar Servicios</h3>
                    <div style={styles.serviceButtons}>
                        {Object.entries(serviceLabels).map(([key, label]) => (
                            <button key={key} onClick={() => handleAddService(key)} style={styles.serviceBtn} disabled={loading === key}>
                                {loading === key ? "Agregando..." : label}
                            </button>
                        ))}
                    </div>
                    <button onClick={handleCheckIn} style={styles.checkInBtn} disabled={loading === "checkin"}>
                        {loading === "checkin" ? "Procesando..." : "🏨 Realizar Check-In"}
                    </button>
                </div>
            )}

            {current.status === "CHECKED_IN" && (
                <button onClick={handleCheckOut} style={styles.checkOutBtn} disabled={loading === "checkout"}>
                    {loading === "checkout" ? "Procesando..." : "🚪 Realizar Check-Out"}
                </button>
            )}
        </div>
    );
}

const styles = {
    container: { background: "#fff", borderRadius: 12, padding: 24, boxShadow: "0 2px 12px rgba(0,0,0,0.1)" },
    title: { color: "#1a1a2e", marginBottom: 16 },
    info: { background: "#f8f9fa", borderRadius: 8, padding: 16, marginBottom: 16, lineHeight: 1.8 },
    keyBox: { background: "#ede9fe", borderRadius: 8, padding: 12, marginBottom: 16, color: "#4f46e5" },
    services: { background: "#f0fdf4", borderRadius: 8, padding: 12, marginBottom: 16 },
    section: { marginTop: 16 },
    serviceButtons: { display: "flex", gap: 10, flexWrap: "wrap", marginBottom: 16 },
    serviceBtn: { padding: "10px 16px", background: "#f3f4f6", border: "1px solid #ddd", borderRadius: 8, cursor: "pointer", fontWeight: 600 },
    checkInBtn: { width: "100%", padding: 14, background: "#10b981", color: "#fff", border: "none", borderRadius: 8, fontWeight: 700, cursor: "pointer", fontSize: 15 },
    checkOutBtn: { width: "100%", padding: 14, background: "#ef4444", color: "#fff", border: "none", borderRadius: 8, fontWeight: 700, cursor: "pointer", fontSize: 15 },
    error: { color: "red" }
};