import { useState } from "react";
import RoomSearch from "./components/RoomSearch";
import RoomCard from "./components/RoomCard";
import ReservationForm from "./components/ReservationForm";
import ReservationPanel from "./components/ReservationPanel";

export default function App() {
    const [rooms, setRooms] = useState([]);
    const [checkIn, setCheckIn] = useState("");
    const [checkOut, setCheckOut] = useState("");
    const [selectedRoom, setSelectedRoom] = useState(null);
    const [reservation, setReservation] = useState(null);
    const [step, setStep] = useState("search");

    const handleResults = (data, ci, co) => {
        setRooms(data);
        setCheckIn(ci);
        setCheckOut(co);
        setStep("results");
    };

    const handleSelectRoom = (room) => {
        setSelectedRoom(room);
        setStep("form");
    };

    const handleReservationSuccess = (data) => {
        setReservation(data);
        setStep("panel");
    };

    return (
        <div style={styles.app}>
            <header style={styles.header}>
                <h1 style={styles.headerTitle}>🏨 Sistema de Reservas de Hotel</h1>
            </header>
            <main style={styles.main}>
                {(step === "search" || step === "results") && (
                    <>
                        <RoomSearch onResults={handleResults} />
                        {step === "results" && (
                            <>
                                <h2 style={styles.subtitle}>
                                    {rooms.length > 0
                                        ? `${rooms.length} habitaciones disponibles`
                                        : "No hay habitaciones disponibles"}
                                </h2>
                                <div style={styles.grid}>
                                    {rooms.map((room) => (
                                        <RoomCard key={room.roomId} room={room} onSelect={handleSelectRoom} />
                                    ))}
                                </div>
                            </>
                        )}
                    </>
                )}
                {step === "form" && (
                    <ReservationForm
                        room={selectedRoom}
                        checkIn={checkIn}
                        checkOut={checkOut}
                        onSuccess={handleReservationSuccess}
                    />
                )}
                {step === "panel" && <ReservationPanel reservation={reservation} />}
            </main>
        </div>
    );
}

const styles = {
    app: { minHeight: "100vh", background: "#f1f5f9", fontFamily: "sans-serif" },
    header: { background: "#4f46e5", padding: "20px 32px" },
    headerTitle: { color: "#fff", margin: 0, fontSize: 24 },
    main: { maxWidth: 900, margin: "32px auto", padding: "0 16px" },
    subtitle: { color: "#1a1a2e", marginBottom: 16 },
    grid: { display: "grid", gridTemplateColumns: "repeat(auto-fill, minmax(220px, 1fr))", gap: 16 }
};