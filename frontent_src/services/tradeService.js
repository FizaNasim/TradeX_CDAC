import api from "../api/api";

// BUY
export const buyStock = (data) => {
    return api.post("/trades", data);
};

// USER
export const getTrades = () => {
    return api.get("/trades/my");
};

// ADMIN
export const getAllTrades = () => {
    return api.get("/trades");
};

export const deleteTrade = (id) => {
    return api.delete(`/trades/${id}`);
};