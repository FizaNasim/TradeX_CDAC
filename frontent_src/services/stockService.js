import api from "../api/api";

export const getAllStocks = () => {

    return api.get("/stocks");

};

export const getStockById = (id) => {

    return api.get(`/stocks/${id}`);

};