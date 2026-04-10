import { useState } from "react";
import { getAvailability } from "../api/hotelApi";

export default function RoomSearch({ onResults }) {
    const [checkIn, setCheckIn] = useState("");
    const [checkOut, setCheckOut] = useState("");
    const [type, setType] = useState("");
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const handleSearch = async () => {
        if (!checkIn || !checkOut) {
            setError("Por favor ingresa las fechas de entrada y salida.");
            return;
        }
        if (checkIn >= checkOut) {
            setError("La fecha de salida debe ser mayor a la de entrada.");
            return;
        }
        setError("");
        setLoading(true);
        try {
            const data = await getAvailability(checkIn, checkOut, type);
            onResults(data, checkIn, checkOut);
        } catch {
            setError("Error al buscar habitaciones. Intenta de nuevo.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div style={styles.container}>
            <h2 style={styles.title}>🏨 Buscar Habitaciones</h2>
            <div style={styles.form}>
                <div style={styles.field}>
                    <label style={styles.label}>Fecha de Entrada</label>
                    <input
                        type="date"
                        value={checkIn}
                        onChange={(e) => setCheckIn(e.target.value)}
                        style={styles.input}
                    />
                </div>
                <div style={styles.field}>
                    <label style={styles.label}>Fecha de Salida</label>
                    <input
                        type="date"
                        value={checkOut}
                        onChange={(e) => setCheckOut(e.target.value)}
                        style={styles.input}
                    />
                </div>
                <div style={styles.field}>
                    <label style={styles.label}>Tipo de Habitación</label>
                    <select
                        value={type}
                        onChange={(e) => setType(e.target.value)}
                        style={styles.input}
                    >
                        <option value="">Todas</option>
                        <option value="SINGLE">Sencilla</option>
                        <option value="DOUBLE">Doble</option>
                        <option value="SUITE">Suite</option>
                    </select>
                </div>
                <button onClick={handleSearch} style={styles.button} disabled={loading}>
                    {loading ? "Buscando..." : "Buscar"}
                </button>
            </div>
            {error && <p style={styles.error}>{error}</p>}
        </div>
    );
}

const styles = {
    container: { background: "#fff", borderRadius: 12, padding: 24, boxShadow: "0 2px 12px rgba(0,0,0,0.1)", marginBottom: 24 },
    title: { color: "#1a1a2e", marginBottom: 16 },
    form: { display: "flex", gap: 16, flexWrap: "wrap", alignItems: "flex-end" },
    field: { display: "flex", flexDirection: "column", gap: 6 },
    label: { fontWeight: 600, color: "#555", fontSize: 14 },
    input: { padding: "10px 14px", borderRadius: 8, border: "1px solid #ddd", fontSize: 14, minWidth: 160 },
    button: { padding: "10px 28px", background: "#4f46e5", color: "#fff", border: "none", borderRadius: 8, fontWeight: 700, cursor: "pointer", fontSize: 15 },
    error: { color: "red", marginTop: 10 }
};