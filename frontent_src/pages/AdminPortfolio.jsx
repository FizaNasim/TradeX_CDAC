import { useEffect, useState } from "react";
import api from "../api/api";
import "./AdminPortfolio.css";

function AdminPortfolio() {

    const [portfolio, setPortfolio] = useState([]);

    useEffect(() => {
        loadPortfolio();
    }, []);


    const loadPortfolio = async () => {

        try {

            const response = await api.get("/portfolio");

            setPortfolio(response.data || []);

        } catch (error) {

            console.log("Portfolio Error:", error);

            setPortfolio([]);

        }

    };


    const totalValue = portfolio.reduce(
        (sum, item) =>
            sum +
            (
                Number(item.currentPrice || 0) *
                Number(item.quantity || 0)
            ),
        0
    );


    const invested = portfolio.reduce(
        (sum, item) =>
            sum +
            (
                Number(item.buyPrice || 0) *
                Number(item.quantity || 0)
            ),
        0
    );


    const profit = totalValue - invested;


    const profitPercent =
        invested > 0
            ? ((profit / invested) * 100).toFixed(2)
            : "0.00";


    const totalQuantity = portfolio.reduce(
        (sum, item) =>
            sum + Number(item.quantity || 0),
        0
    );


    const uniqueUsers = [
        ...new Set(
            portfolio.map(item => item.userName)
        )
    ].filter(Boolean);


    return (

        <div className="admin-portfolio-page">

            {/* HEADER */}

            <div className="admin-portfolio-topbar">

                <div>

                    <span className="admin-portfolio-eyebrow">
                        ADMIN / INVESTMENT ANALYTICS
                    </span>

                    <h1>
                        Portfolio Intelligence
                    </h1>

                    <p>
                        Analyse user holdings, investments and market performance.
                    </p>

                </div>


                <div className="admin-portfolio-live">

                    <span></span>

                    MARKET OPEN

                </div>

            </div>


            {/* MAIN METRICS */}

            <div className="admin-portfolio-metrics">

                <div className="admin-portfolio-metric">

                    <span>
                        TOTAL PORTFOLIO VALUE
                    </span>

                    <strong>
                        ₹ {totalValue.toFixed(2)}
                    </strong>

                    <small>
                        Current market valuation
                    </small>

                </div>


                <div className="admin-portfolio-metric">

                    <span>
                        TOTAL INVESTMENT
                    </span>

                    <strong>
                        ₹ {invested.toFixed(2)}
                    </strong>

                    <small>
                        Original purchase value
                    </small>

                </div>


                <div className={
                    profit >= 0
                        ? "admin-portfolio-metric admin-portfolio-profit"
                        : "admin-portfolio-metric admin-portfolio-loss"
                }>

                    <span>
                        OVERALL P/L
                    </span>

                    <strong>
                        {profit >= 0 ? "+" : ""}
                        ₹ {profit.toFixed(2)}
                    </strong>

                    <small>
                        {profit >= 0 ? "+" : ""}
                        {profitPercent}% return
                    </small>

                </div>


                <div className="admin-portfolio-metric">

                    <span>
                        TOTAL QUANTITY
                    </span>

                    <strong>
                        {totalQuantity}
                    </strong>

                    <small>
                        Shares held across users
                    </small>

                </div>

            </div>


            {/* MARKET SECTION */}

            <div className="admin-portfolio-market-section">

                <div className="admin-portfolio-market-main">

                    <div className="admin-portfolio-section-title">

                        <div>

                            <span>
                                MARKET SNAPSHOT
                            </span>

                            <h2>
                                Market Overview
                            </h2>

                        </div>

                        <div className="admin-portfolio-market-tag">
                            LIVE
                        </div>

                    </div>


                    <div className="admin-portfolio-index-grid">

                        <div className="admin-portfolio-index-card">

                            <div>
                                NIFTY 50
                            </div>

                            <strong>
                                +1.25%
                            </strong>

                            <span>
                                ▲ Positive
                            </span>

                        </div>


                        <div className="admin-portfolio-index-card admin-portfolio-index-negative">

                            <div>
                                BANK NIFTY
                            </div>

                            <strong>
                                -0.45%
                            </strong>

                            <span>
                                ▼ Negative
                            </span>

                        </div>


                        <div className="admin-portfolio-index-card">

                            <div>
                                IT INDEX
                            </div>

                            <strong>
                                +0.80%
                            </strong>

                            <span>
                                ▲ Positive
                            </span>

                        </div>

                    </div>

                </div>


                {/* ANALYTICS SIDE */}

                <div className="admin-portfolio-analytics">

                    <span>
                        PLATFORM OVERVIEW
                    </span>

                    <h2>
                        Investor Activity
                    </h2>

                    <div className="admin-portfolio-analytics-row">

                        <span>
                            Active Investors
                        </span>

                        <strong>
                            {uniqueUsers.length}
                        </strong>

                    </div>


                    <div className="admin-portfolio-analytics-row">

                        <span>
                            Holdings
                        </span>

                        <strong>
                            {portfolio.length}
                        </strong>

                    </div>


                    <div className="admin-portfolio-analytics-row">

                        <span>
                            Market Status
                        </span>

                        <strong className="admin-portfolio-open">
                            OPEN
                        </strong>

                    </div>

                </div>

            </div>


            {/* HOLDINGS */}

            <div className="admin-portfolio-holdings">

                <div className="admin-portfolio-holdings-header">

                    <div>

                        <span>
                            USER INVESTMENTS
                        </span>

                        <h2>
                            Holdings Monitor
                        </h2>

                    </div>


                    <div className="admin-portfolio-holding-count">

                        {portfolio.length} Holdings

                    </div>

                </div>


                {portfolio.length === 0 ? (

                    <div className="admin-portfolio-empty">

                        <div>
                            📊
                        </div>

                        <h3>
                            No Portfolio Data
                        </h3>

                        <p>
                            No user holdings are currently available.
                        </p>

                    </div>

                ) : (

                    <div className="admin-portfolio-holdings-list">

                        {portfolio.map((item, index) => {

                            const itemInvested =
                                Number(item.buyPrice || 0) *
                                Number(item.quantity || 0);


                            const itemCurrent =
                                Number(item.currentPrice || 0) *
                                Number(item.quantity || 0);


                            const itemProfit =
                                itemCurrent - itemInvested;


                            return (

                                <div
                                    className="admin-portfolio-holding-row"
                                    key={
                                        item.portfolioId || index
                                    }
                                >

                                    <div className="admin-portfolio-user">

                                        <div className="admin-portfolio-user-icon">

                                            {item.userName
                                                ?.charAt(0)
                                                ?.toUpperCase() || "U"}

                                        </div>

                                        <div>

                                            <h3>
                                                {item.userName || "User"}
                                            </h3>

                                            <span>
                                                Investor
                                            </span>

                                        </div>

                                    </div>


                                    <div className="admin-portfolio-stock">

                                        <strong>
                                            {item.companyName || "Unknown"}
                                        </strong>

                                        <span>
                                            {item.symbol || "Stock"}
                                        </span>

                                    </div>


                                    <div className="admin-portfolio-data">

                                        <span>
                                            QUANTITY
                                        </span>

                                        <strong>
                                            {item.quantity || 0}
                                        </strong>

                                    </div>


                                    <div className="admin-portfolio-data">

                                        <span>
                                            BUY PRICE
                                        </span>

                                        <strong>
                                            ₹ {item.buyPrice || 0}
                                        </strong>

                                    </div>


                                    <div className="admin-portfolio-data">

                                        <span>
                                            CURRENT
                                        </span>

                                        <strong>
                                            ₹ {item.currentPrice || 0}
                                        </strong>

                                    </div>


                                    <div className={
                                        itemProfit >= 0
                                            ? "admin-portfolio-result admin-portfolio-result-profit"
                                            : "admin-portfolio-result admin-portfolio-result-loss"
                                    }>

                                        <span>
                                            P/L
                                        </span>

                                        <strong>
                                            {itemProfit >= 0 ? "+" : ""}
                                            ₹ {itemProfit.toFixed(2)}
                                        </strong>

                                    </div>

                                </div>

                            );

                        })}

                    </div>

                )}

            </div>


            {/* INFO */}

            <div className="admin-portfolio-note">

                <div>
                    📈
                </div>

                <div>

                    <h3>
                        Portfolio Analytics
                    </h3>

                    <p>
                        This dashboard gives administrators an overview
                        of virtual investments and current portfolio performance.
                    </p>

                </div>

            </div>

        </div>

    );

}

export default AdminPortfolio;