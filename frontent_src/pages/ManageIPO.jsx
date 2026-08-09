import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api/api";
import {
    addIPO,
    deleteIPO,
    getAllIPO
} from "../services/ipoService";

function ManageIPO() {

    const navigate = useNavigate();

    const [ipos, setIpos] = useState([]);
    const [applications, setApplications] = useState([]);

    const [form, setForm] = useState({
        companyName: "",
        priceBand: "",
        openDate: "",
        closeDate: ""
    });

    useEffect(() => {

        loadIPOs();
        loadApplications();

    }, []);

    const loadIPOs = async () => {

        try {

            const res = await getAllIPO();

            setIpos(res.data || []);

        } catch (err) {

            console.log(err);

        }

    };

    const loadApplications = async () => {

        try {

            const res = await api.get("/ipo-applications");

            setApplications(res.data);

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

    const handleSubmit = async (e) => {

        e.preventDefault();

        if (
            !form.companyName ||
            !form.priceBand ||
            !form.openDate ||
            !form.closeDate
        ) {

            alert("Please fill all fields");
            return;

        }

        try {

            await addIPO(form);

            alert("IPO Added Successfully");

            setForm({
                companyName: "",
                priceBand: "",
                openDate: "",
                closeDate: ""
            });

            loadIPOs();

        } catch (err) {

            console.log(err);

            alert("Unable to Add IPO");

        }

    };

    const handleDelete = async (id) => {

        if (!window.confirm("Delete IPO?"))
            return;

        try {

            await deleteIPO(id);

            alert("IPO Deleted Successfully");

            loadIPOs();

        } catch (err) {

            console.log(err);

        }

    };

    const updateStatus = async (id, status) => {

        try {

            await api.put(
                `/ipo-applications/${id}/status?status=${status}`
            );

            alert("Status Updated");

            loadApplications();

        } catch (err) {

            console.log(err);

            alert("Unable to update status");

        }

    };

    return (

        <div className="container mt-4">

            <button
                className="btn btn-secondary mb-3"
                onClick={() => navigate("/admin")}
            >
                ← Back
            </button>

            <h2 className="mb-4">

                IPO Management

            </h2>

            <form onSubmit={handleSubmit}>

                <input
                    className="form-control mb-3"
                    placeholder="Company Name"
                    name="companyName"
                    value={form.companyName}
                    onChange={handleChange}
                />

                <input
                    type="number"
                    className="form-control mb-3"
                    placeholder="Price Band"
                    name="priceBand"
                    value={form.priceBand}
                    onChange={handleChange}
                />

                <label>Open Date</label>

                <input
                    type="date"
                    className="form-control mb-3"
                    name="openDate"
                    value={form.openDate}
                    onChange={handleChange}
                />

                <label>Close Date</label>

                <input
                    type="date"
                    className="form-control mb-3"
                    name="closeDate"
                    value={form.closeDate}
                    onChange={handleChange}
                />

                <button className="btn btn-success">

                    Add IPO

                </button>

            </form>

            <hr />

            <h4>IPO List</h4>

            <table className="table table-bordered">

                <thead>

                    <tr>

                        <th>ID</th>
                        <th>Company</th>
                        <th>Price</th>
                        <th>Open</th>
                        <th>Close</th>
                        <th>Action</th>

                    </tr>

                </thead>

                <tbody>

                    {

                        ipos.map((ipo) => (

                            <tr key={ipo.ipoId}>

                                <td>{ipo.ipoId}</td>

                                <td>{ipo.companyName}</td>

                                <td>{ipo.priceBand}</td>

                                <td>{ipo.openDate}</td>

                                <td>{ipo.closeDate}</td>

                                <td>

                                    <button
                                        className="btn btn-danger btn-sm"
                                        onClick={() =>
                                            handleDelete(ipo.ipoId)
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

            <hr />

            <h3>IPO Applications</h3>

            <table className="table table-striped">

                <thead>

                    <tr>

                        <th>User</th>
                        <th>Company</th>
                        <th>Lots</th>
                        <th>Amount</th>
                        <th>Status</th>
                        <th>Action</th>

                    </tr>

                </thead>

                <tbody>

                    {

                        applications.map((app) => (

                            <tr key={app.applicationId}>

                                <td>{app.userName}</td>

                                <td>{app.companyName}</td>

                                <td>{app.lots}</td>

                                <td>₹ {app.amount}</td>

                                <td>{app.status}</td>

                                <td>

                                    <button
                                        className="btn btn-success btn-sm me-2"
                                        onClick={() =>
                                            updateStatus(
                                                app.applicationId,
                                                "APPROVED"
                                            )
                                        }
                                    >

                                        Approve

                                    </button>

                                    <button
                                        className="btn btn-danger btn-sm"
                                        onClick={() =>
                                            updateStatus(
                                                app.applicationId,
                                                "REJECTED"
                                            )
                                        }
                                    >

                                        Reject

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

export default ManageIPO;