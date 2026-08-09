import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api/api";
import "./Orders.css";

function Orders() {

    const navigate = useNavigate();

    const [orders, setOrders] = useState([]);

    useEffect(() => {

        fetchOrders();

    }, []);

    const fetchOrders = async () => {

        try {

            const response = await api.get("/trades/my");

            setOrders(response.data);

        }

        catch (error) {

            console.log(error);

            alert("Unable to load Orders");

        }

    };

    const sellAgain = (order) => {

        navigate("/trade", {

            state: {

                stock: {

                    stockId: order.stockId,

                    companyName: order.companyName,

                    currentPrice: order.price

                },

                type: "SELL"

            }

        });

    };

    return (

        <div className="container py-5">

            <h2 className="text-white mb-4">

                My Orders

            </h2>

            <table className="table table-dark table-hover">

                <thead>

                <tr>

                    <th>Company</th>

                    <th>Type</th>

                    <th>Qty</th>

                    <th>Price</th>

                    <th>Date</th>

                    <th>Action</th>

                </tr>

                </thead>

                <tbody>

                {

                    orders.map(order => (

                        <tr key={order.tradeId}>

                            <td>{order.companyName}</td>

                            <td className={order.tradeType === "BUY" ? "text-success" : "text-danger"}>

                                {order.tradeType}

                            </td>

                            <td>{order.quantity}</td>

                            <td>₹ {order.price}</td>

                            <td>{order.tradeDate}</td>

                            <td>

                                {

                                    order.tradeType === "BUY" && (

                                        <button

                                            className="btn btn-danger btn-sm"

                                            onClick={() => sellAgain(order)}

                                        >

                                            SELL

                                        </button>

                                    )

                                }

                            </td>

                        </tr>

                    ))

                }

                </tbody>

            </table>

        </div>

    );

}

export default Orders;