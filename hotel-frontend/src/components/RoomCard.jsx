export default function RoomCard({ room, onSelect }) {
    const typeLabels = { SINGLE: "Sencilla", DOUBLE: "Doble", SUITE: "Suite" };

    return (
        <div style={styles.card}>
            <div style={styles.badge}>{typeLabels[room.roomType] || room.roomType}</div>
            <h3 style={styles.number}>Habitación {room.roomNumber}</h3>
            <p style={styles.price}>Precio base: <strong>${room.basePrice}/noche</strong></p>
            <p style={styles.total}>Total estimado: <strong style={{ color: "#4f46e5" }}>${room.totalPrice.toFixed(2)}</strong></p>
            {room.highSeason && <p style={styles.season}>🔥 Temporada Alta (+50%)</p>}
            <button onClick={() => onSelect(room)} style={styles.button}>
                Seleccionar
            </button>
        </div>
    );
}

const styles = {
    card: { background: "#fff", borderRadius: 12, padding: 20, boxShadow: "0 2px 12px rgba(0,0,0,0.1)", display: "flex", flexDirection: "column", gap: 8, minWidth: 200 },
    badge: { background: "#ede9fe", color: "#4f46e5", borderRadius: 6, padding: "4px 10px", fontSize: 12, fontWeight: 700, width: "fit-content" },
    number: { margin: 0, color: "#1a1a2e" },
    price: { margin: 0, color: "#555", fontSize: 14 },
    total: { margin: 0, fontSize: 15 },
    season: { margin: 0, color: "#f59e0b", fontSize: 13 },
    button: { marginTop: 8, padding: "10px", background: "#4f46e5", color: "#fff", border: "none", borderRadius: 8, fontWeight: 700, cursor: "pointer" }
};