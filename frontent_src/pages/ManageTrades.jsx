import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

import {
  getAllTrades,
  deleteTrade
} from "../services/tradeService";

function ManageTrades() {

  const navigate = useNavigate();

  const [trades, setTrades] = useState([]);

  useEffect(() => {

    loadTrades();

  }, []);

  const loadTrades = async () => {

    try {

      const res = await getAllTrades();

      setTrades(res.data || []);

    } catch (error) {

      console.log(error);

      alert("Unable to load trades");

    }

  };

  const handleDelete = async (id) => {

    if (!window.confirm("Delete this trade?")) {

      return;

    }

    try {

      await deleteTrade(id);

      alert("Trade Deleted");

      loadTrades();

    } catch (error) {

      console.log(error);

      alert("Unable to delete trade");

    }

  };

  return (

    <div className="container py-4">

      <button
        className="btn btn-secondary mb-4"
        onClick={() => navigate("/admin")}
      >
        ← Back
      </button>

      <h2 className="mb-4">
        Trade History
      </h2>

      <table className="table table-bordered table-striped">

        <thead>

          <tr>

            <th>ID</th>
            <th>User</th>
            <th>Company</th>
            <th>Symbol</th>
            <th>Type</th>
            <th>Qty</th>
            <th>Price</th>
            <th>Date</th>
            <th>Action</th>

          </tr>

        </thead>

        <tbody>

          {

            trades.length === 0 ?

              <tr>

                <td colSpan="9" className="text-center">

                  No Trades Found

                </td>

              </tr>

              :

              trades.map((trade) => (

                <tr key={trade.tradeId}>

                  <td>{trade.tradeId}</td>

                  <td>{trade.userName}</td>

                  <td>{trade.companyName}</td>

                  <td>{trade.symbol}</td>

                  <td>

                    {

                      trade.tradeType === "BUY"

                        ?

                        <span className="badge bg-success">

                          BUY

                        </span>

                        :

                        <span className="badge bg-danger">

                          SELL

                        </span>

                    }

                  </td>

                  <td>{trade.quantity}</td>

                  <td>₹ {trade.price}</td>

                  <td>

                    {

                      trade.tradeDate
                        ?.replace("T", " ")
                        ?.substring(0, 16)

                    }

                  </td>

                  <td>

                    <button

                      className="btn btn-danger btn-sm"

                      onClick={() =>
                        handleDelete(trade.tradeId)
                      }

                    >

                      Delete

                    </button>

                  </td>

                </tr>

              ))

          }

        </tbody>

      </table>

    </div>

  );

}

export default ManageTrades;