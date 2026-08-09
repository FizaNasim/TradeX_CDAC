import { useEffect, useState } from "react";
import api from "../api/api";
import "./AdminOrders.css";

function AdminOrders() {

    const [orders, setOrders] = useState([]);
    const [search, setSearch] = useState("");
    const [filter, setFilter] = useState("ALL");

    useEffect(() => {
        loadOrders();
    }, []);

    const loadOrders = async () => {

        try {

            const response = await api.get("/trades");

            setOrders(response.data || []);

        } catch (error) {

            console.log("Orders Error:", error);
            setOrders([]);

        }

    };


    const buyCount = orders.filter(
        order => order.tradeType === "BUY"
    ).length;


    const sellCount = orders.filter(
        order => order.tradeType === "SELL"
    ).length;


    const filteredOrders = orders.filter(order => {

        const typeMatch =
            filter === "ALL" ||
            order.tradeType === filter;


        const searchText =
            search.toLowerCase();


        const company =
            String(order.companyName || "").toLowerCase();


        const user =
            String(order.userName || "").toLowerCase();


        return (
            typeMatch &&
            (
                company.includes(searchText) ||
                user.includes(searchText)
            )
        );

    });


    return (

        <div className="admin-orders-page">

            {/* HEADER */}

            <div className="admin-orders-topbar">

                <div>

                    <span className="admin-orders-eyebrow">
                        ADMIN CONTROL / TRADE MONITOR
                    </span>

                    <h1>
                        Trade Activity Center
                    </h1>

                    <p>
                        Monitor and review every user trading transaction.
                    </p>

                </div>


                <div className="admin-orders-market-status">

                    <span></span>

                    MARKET ACTIVE

                </div>

            </div>


            {/* STATISTICS */}

            <div className="admin-orders-stat-grid">

                <div className="admin-orders-stat-card">

                    <div className="admin-orders-stat-icon admin-orders-total-icon">
                        #
                    </div>

                    <div>

                        <span>Total Trades</span>

                        <strong>
                            {orders.length}
                        </strong>

                        <small>
                            All transactions
                        </small>

                    </div>

                </div>


                <div className="admin-orders-stat-card admin-orders-buy-card">

                    <div className="admin-orders-stat-icon">
                        ↑
                    </div>

                    <div>

                        <span>BUY Transactions</span>

                        <strong>
                            {buyCount}
                        </strong>

                        <small>
                            Purchase activity
                        </small>

                    </div>

                </div>


                <div className="admin-orders-stat-card admin-orders-sell-card">

                    <div className="admin-orders-stat-icon">
                        ↓
                    </div>

                    <div>

                        <span>SELL Transactions</span>

                        <strong>
                            {sellCount}
                        </strong>

                        <small>
                            Selling activity
                        </small>

                    </div>

                </div>

            </div>


            {/* MAIN PANEL */}

            <div className="admin-orders-panel">

                <div className="admin-orders-panel-header">

                    <div>

                        <span>
                            TRANSACTION MONITOR
                        </span>

                        <h2>
                            User Trading Activity
                        </h2>

                    </div>


                    <div className="admin-orders-result-count">

                        {filteredOrders.length} Results

                    </div>

                </div>


                {/* CONTROLS */}

                <div className="admin-orders-controls">

                    <div className="admin-orders-filter-buttons">

                        <button
                            className={
                                filter === "ALL"
                                    ? "admin-orders-filter-active"
                                    : ""
                            }
                            onClick={() => setFilter("ALL")}
                        >
                            All
                        </button>


                        <button
                            className={
                                filter === "BUY"
                                    ? "admin-orders-filter-active admin-orders-buy-filter"
                                    : ""
                            }
                            onClick={() => setFilter("BUY")}
                        >
                            BUY
                        </button>


                        <button
                            className={
                                filter === "SELL"
                                    ? "admin-orders-filter-active admin-orders-sell-filter"
                                    : ""
                            }
                            onClick={() => setFilter("SELL")}
                        >
                            SELL
                        </button>

                    </div>


                    <input
                        className="admin-orders-search"
                        type="text"
                        placeholder="Search user or company..."
                        value={search}
                        onChange={(e) => setSearch(e.target.value)}
                    />

                </div>


                {/* ORDER CARDS */}

                <div className="admin-orders-list">

                    {filteredOrders.length === 0 ? (

                        <div className="admin-orders-empty">

                            <div>
                                📋
                            </div>

                            <h3>
                                No Transactions Found
                            </h3>

                            <p>
                                There are no matching trading records.
                            </p>

                        </div>

                    ) : (

                        filteredOrders.map((order, index) => (

                            <div
                                className="admin-orders-row"
                                key={order.tradeId || index}
                            >

                                {/* COMPANY */}

                                <div className="admin-orders-company">

                                    <div className="admin-orders-company-icon">

                                        {order.companyName
                                            ?.charAt(0)
                                            ?.toUpperCase() || "S"}

                                    </div>

                                    <div>

                                        <h3>
                                            {order.companyName || "Unknown Stock"}
                                        </h3>

                                        <span>
                                            Trade #{order.tradeId || "-"}
                                        </span>

                                    </div>

                                </div>


                                {/* USER */}

                                <div className="admin-orders-data">

                                    <span>USER</span>

                                    <strong>
                                        {order.userName || "User"}
                                    </strong>

                                </div>


                                {/* TYPE */}

                                <div className="admin-orders-data">

                                    <span>TYPE</span>

                                    <strong
                                        className={
                                            order.tradeType === "BUY"
                                                ? "admin-orders-buy-text"
                                                : "admin-orders-sell-text"
                                        }
                                    >
                                        {order.tradeType || "TRADE"}
                                    </strong>

                                </div>


                                {/* QUANTITY */}

                                <div className="admin-orders-data">

                                    <span>QUANTITY</span>

                                    <strong>
                                        {order.quantity || 0}
                                    </strong>

                                </div>


                                {/* PRICE */}

                                <div className="admin-orders-data">

                                    <span>PRICE</span>

                                    <strong>
                                        ₹ {order.price || 0}
                                    </strong>

                                </div>


                                {/* STATUS */}

                                <div className="admin-orders-status">

                                    <span>
                                        COMPLETED
                                    </span>

                                </div>

                            </div>

                        ))

                    )}

                </div>

            </div>


            {/* FOOTER INFO */}

            <div className="admin-orders-info">

                <div>
                    🛡️
                </div>

                <div>

                    <h3>
                        Administrator View
                    </h3>

                    <p>
                        This section is for monitoring user trade activity.
                        Orders shown here are fetched from the trading system.
                    </p>

                </div>

            </div>

        </div>

    );

}

export default AdminOrders;