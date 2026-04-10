export default function InvoiceView({ invoice }) {
    return (
        <div style={styles.container}>
            <h2 style={styles.title}>🧾 Factura Final</h2>
            <div style={styles.card}>
                <p><strong>Código de reserva:</strong> {invoice.reservationId}</p>
                <p><strong>Huésped:</strong> {invoice.guestName}</p>
                <p><strong>Noches:</strong> {invoice.numberOfNights}</p>
                <hr />
                <p><strong>Total habitación:</strong> ${invoice.roomTotal?.toFixed(2)}</p>
                {Object.entries(invoice.serviceBreakdown || {}).map(([key, val]) => (
                    <p key={key}><strong>{key}:</strong> ${val?.toFixed(2)}</p>
                ))}
                <hr />
                <p style={styles.total}>💰 Total a pagar: <strong>${invoice.grandTotal?.toFixed(2)}</strong></p>
            </div>
            <p style={styles.thanks}>¡Gracias por hospedarse con nosotros! 🌟</p>
        </div>
    );
}

const styles = {
    container: { background: "#fff", borderRadius: 12, padding: 24, boxShadow: "0 2px 12px rgba(0,0,0,0.1)", textAlign: "center" },
    title: { color: "#1a1a2e", marginBottom: 20 },
    card: { background: "#f8f9fa", borderRadius: 8, padding: 20, textAlign: "left", lineHeight: 2 },
    total: { fontSize: 18, color: "#4f46e5" },
    thanks: { marginTop: 20, color: "#10b981", fontWeight: 700, fontSize: 16 }
};