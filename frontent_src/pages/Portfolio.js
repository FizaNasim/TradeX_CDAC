
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api/api";
import "./Portfolio.css";

function Portfolio() {

    const navigate = useNavigate();

    const [portfolio, setPortfolio] = useState([]);
    const [loading, setLoading] = useState(true);

    const [summary, setSummary] = useState({
        currentBalance: 0,
        totalInvestment: 0,
        portfolioValue: 0,
        profitLoss: 0
    });


    useEffect(() => {
        fetchPortfolio();
        fetchSummary();
    }, []);


    // =========================================================
    // FETCH PORTFOLIO
    // =========================================================

    const fetchPortfolio = async () => {

        try {

            const userId =
                localStorage.getItem("userId");

            const response =
                await api.get(
                    `/portfolio/user/${userId}`
                );

            setPortfolio(
                response.data || []
            );

        } catch (error) {

            console.log(error);

            alert(
                "Unable to load portfolio"
            );

        }

        setLoading(false);
    };


    // =========================================================
    // FETCH SUMMARY
    // =========================================================

    const fetchSummary = async () => {

        try {

            const response =
                await api.get(
                    "/portfolio/summary"
                );

            setSummary(
                response.data
            );

        } catch (error) {

            console.log(error);

        }
    };


    // =========================================================
    // SELL STOCK
    // =========================================================

    const sellStock = (item) => {

        navigate("/trade", {

            state: {

                stock: {

                    stockId: item.stockId,

                    companyName:
                        item.companyName,

                    // IMPORTANT:
                    // Send CURRENT MARKET PRICE
                    // NOT BUY PRICE
                    currentPrice:
                        item.currentPrice

                },

                type: "SELL"

            }

        });
    };


    // =========================================================
    // LOADING
    // =========================================================

    if (loading) {

        return (

            <div className="container py-5">

                <h3 className="text-white">
                    Loading Portfolio...
                </h3>

            </div>
        );
    }


    return (

        <div className="container py-5">

            <h2 className="text-white mb-4">
                My Portfolio
            </h2>


            {/* =================================================
                SUMMARY
            ================================================= */}

            <div className="row mb-4">


                {/* CURRENT BALANCE */}

                <div className="col-md-3">

                    <div className="card text-center p-3">

                        <h6>
                            Current Balance
                        </h6>

                        <h4>
                            ₹{" "}
                            {Number(
                                summary.currentBalance
                            ).toFixed(2)}
                        </h4>

                    </div>

                </div>


                {/* TOTAL INVESTMENT */}

                <div className="col-md-3">

                    <div className="card text-center p-3">

                        <h6>
                            Total Investment
                        </h6>

                        <h4>
                            ₹{" "}
                            {Number(
                                summary.totalInvestment
                            ).toFixed(2)}
                        </h4>

                    </div>

                </div>


                {/* PORTFOLIO VALUE */}

                <div className="col-md-3">

                    <div className="card text-center p-3">

                        <h6>
                            Portfolio Value
                        </h6>

                        <h4>
                            ₹{" "}
                            {Number(
                                summary.portfolioValue
                            ).toFixed(2)}
                        </h4>

                    </div>

                </div>


                {/* PROFIT / LOSS */}

                <div className="col-md-3">

                    <div className="card text-center p-3">

                        <h6>
                            Profit / Loss
                        </h6>

                        <h4
                            style={{
                                color:
                                    Number(
                                        summary.profitLoss
                                    ) >= 0
                                        ? "green"
                                        : "red"
                            }}
                        >

                            ₹{" "}
                            {Number(
                                summary.profitLoss
                            ).toFixed(2)}

                        </h4>

                    </div>

                </div>

            </div>


            {/* =================================================
                PORTFOLIO TABLE
            ================================================= */}

            <table className="table table-dark table-hover">

                <thead>

                    <tr>

                        <th>
                            Company
                        </th>

                        <th>
                            Symbol
                        </th>

                        <th>
                            Quantity
                        </th>

                        <th>
                            Buy Price
                        </th>

                        <th>
                            Current Price
                        </th>

                        <th>
                            Profit / Loss
                        </th>

                        <th>
                            Action
                        </th>

                    </tr>

                </thead>


                <tbody>

                    {

                        portfolio.length > 0

                            ?

                            portfolio.map(item => (

                                <tr
                                    key={
                                        item.portfolioId
                                    }
                                >

                                    <td>
                                        {
                                            item.companyName
                                        }
                                    </td>


                                    <td>
                                        {
                                            item.symbol
                                        }
                                    </td>


                                    <td>
                                        {
                                            item.quantity
                                        }
                                    </td>


                                    <td>
                                        ₹{" "}
                                        {Number(
                                            item.buyPrice
                                        ).toFixed(2)}
                                    </td>


                                    <td>
                                        ₹{" "}
                                        {Number(
                                            item.currentPrice
                                        ).toFixed(2)}
                                    </td>


                                    <td
                                        style={{
                                            color:
                                                Number(
                                                    item.profitLoss
                                                ) >= 0
                                                    ? "green"
                                                    : "red",
                                            fontWeight:
                                                "bold"
                                        }}
                                    >

                                        ₹{" "}
                                        {Number(
                                            item.profitLoss
                                        ).toFixed(2)}

                                    </td>


                                    <td>

                                        <button
                                            className="btn btn-danger btn-sm"

                                            onClick={() =>
                                                sellStock(
                                                    item
                                                )
                                            }
                                        >

                                            SELL

                                        </button>

                                    </td>

                                </tr>

                            ))

                            :

                            <tr>

                                <td
                                    colSpan="7"
                                    className="text-center"
                                >

                                    No Stocks Available

                                </td>

                            </tr>

                    }

                </tbody>

            </table>

        </div>
    );
}

export default Portfolio;
