import { useEffect, useState } from "react";
import api from "../api/api";

function ManageStocks() {

    const [stocks, setStocks] = useState([]);
    const [prices, setPrices] = useState({});

    const [form, setForm] = useState({
        companyName: "",
        symbol: "",
        currentPrice: ""
    });

    useEffect(() => {
        loadStocks();
    }, []);

    const loadStocks = async () => {

        try {

            const res = await api.get("/stocks");

            setStocks(res.data);

        } catch (err) {

            console.log(err);

        }

    };

    const handleChange = (e) => {

        setForm({

            ...form,

            [e.target.name]: e.target.value

        });

    };

    const addStock = async (e) => {

        e.preventDefault();

        try {

            await api.post("/stocks", form);

            alert("Stock Added");

            setForm({
                companyName: "",
                symbol: "",
                currentPrice: ""
            });

            loadStocks();

        } catch (err) {

            console.log(err);

            alert("Unable to add stock");

        }

    };

    const deleteStock = async (id) => {

        if (!window.confirm("Delete Stock?")) return;

        await api.delete("/stocks/" + id);

        loadStocks();

    };
    const updatePrice = async (id) => {

    try {

        await api.put(
            `/stocks/${id}/price?price=${prices[id]}`
        );

        alert("Price Updated");

        loadStocks();

    } catch(err){

        console.log(err);

        alert("Unable to update price");

    }

};

    return (

        <div className="container py-5">

            <h2 className="text-white mb-4">
                Manage Stocks
            </h2>

            <form onSubmit={addStock}>

                <input
                    className="form-control mb-2"
                    placeholder="Company Name"
                    name="companyName"
                    value={form.companyName}
                    onChange={handleChange}
                />

                <input
                    className="form-control mb-2"
                    placeholder="Symbol"
                    name="symbol"
                    value={form.symbol}
                    onChange={handleChange}
                />

                <input
                    className="form-control mb-3"
                    placeholder="Price"
                    name="currentPrice"
                    value={form.currentPrice}
                    onChange={handleChange}
                />

                <button className="btn btn-success mb-4">
                    Add Stock
                </button>

            </form>

            <table className="table table-dark">

                <thead>

                    <tr>

                        <th>ID</th>

                        <th>Company</th>

                        <th>Symbol</th>

                        <th>Price</th>

                        <th>Action</th>

                    </tr>

                </thead>

                <tbody>

                    {

                        stocks.map(stock => (

                            <tr key={stock.stockId}>

                                <td>{stock.stockId}</td>

                                <td>{stock.companyName}</td>

                                <td>{stock.symbol}</td>

                               <td>

₹{stock.currentPrice}

<br/>

<input
    type="number"
    className="form-control mt-2"
    placeholder="New Price"
    value={prices[stock.stockId] || ""}
    onChange={(e)=>
        setPrices({
            ...prices,
            [stock.stockId]: e.target.value
        })
    }
/>

<button
    className="btn btn-warning btn-sm mt-2"
    onClick={()=>updatePrice(stock.stockId)}
>
    Update Price
</button>


</td>

                                <td>

                                    <button
                                        className="btn btn-danger btn-sm"
                                        onClick={() => deleteStock(stock.stockId)}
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

export default ManageStocks;