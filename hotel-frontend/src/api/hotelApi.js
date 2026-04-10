const BASE_URL = import.meta.env.VITE_API_URL || "http://localhost:8080";

export const getAvailability = async (checkIn, checkOut, type) => {
    const params = new URLSearchParams({ checkIn, checkOut });
    if (type) params.append("type", type);
    const res = await fetch(`${BASE_URL}/api/hotel/availability?${params}`);
    return res.json();
};

export const createReservation = async (data) => {
    const res = await fetch(`${BASE_URL}/api/hotel/reserve`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data),
    });
    return res.json();
};

export const addService = async (reservationId, serviceType) => {
    const res = await fetch(
        `${BASE_URL}/api/hotel/services/${reservationId}?serviceType=${serviceType}`,
        { method: "POST" }
    );
    return res.json();
};

export const doCheckIn = async (reservationId) => {
    const res = await fetch(`${BASE_URL}/api/hotel/checkin/${reservationId}`, {
        method: "PUT",
    });
    return res.text();
};

export const doCheckOut = async (reservationId) => {
    const res = await fetch(`${BASE_URL}/api/hotel/checkout/${reservationId}`, {
        method: "PUT",
    });
    return res.json();
};

export const getReservation = async (reservationId) => {
    const res = await fetch(`${BASE_URL}/api/hotel/reservation/${reservationId}`);
    return res.json();
};