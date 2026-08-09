import api from "../api/api";

// USER
export const getAllIPO = () => {
    return api.get("/ipos");
};

export const applyIPO = (data) => {
    return api.post("/ipo-applications", data);
};

// ADMIN
export const addIPO = (data) => {
    return api.post("/ipos", data);
};

export const deleteIPO = (id) => {
    return api.delete(`/ipos/${id}`);
};