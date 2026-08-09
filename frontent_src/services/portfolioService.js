import axios from "axios";

const API_URL = "http://localhost:8080/ipos";

const getToken = () => {
    return localStorage.getItem("token");
};

const authHeader = () => {
    return {
        headers: {
            Authorization: `Bearer ${getToken()}`
        }
    };
};

export const getAllIPOs = () => {
    return axios.get(API_URL, authHeader());
};

export const addIPO = (ipo) => {
    return axios.post(API_URL, ipo, authHeader());
};

export const deleteIPO = (id) => {
    return axios.delete(`${API_URL}/${id}`, authHeader());
};