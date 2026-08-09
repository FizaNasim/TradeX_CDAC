import { useEffect, useState } from "react";
import api from "../api/api";
import "./IPO.css";

function IPO() {

    const [ipos, setIpos] = useState([]);
    const [applications, setApplications] = useState([]);

    useEffect(() => {

        loadIPO();
        loadApplications();

    }, []);

    const loadIPO = async () => {

        try {

            const response = await api.get("/ipos");

            setIpos(response.data);

        } catch (error) {

            console.log(error);
            alert("Unable to load IPOs");

        }

    };

    const loadApplications = async () => {

        try {

            const userId = localStorage.getItem("userId");

            if (!userId) return;

            const response = await api.get(
                "/ipo-applications/user/" + userId
            );

            setApplications(response.data);

        } catch (error) {

            console.log(error);

        }

    };

    const applyIPO = async (ipo) => {

        try {

            const userId = localStorage.getItem("userId");

            if (!userId) {

                alert("Please Login Again");
                return;

            }

            const data = {

                ipoId: ipo.ipoId,
                userId: Number(userId),
                lots: 1

            };

            await api.post("/ipo-applications", data);

            alert("IPO Applied Successfully");

            loadApplications();

        } catch (error) {

            console.log(error);

            alert(
                error.response?.data?.message ||
                "IPO Application Failed"
            );

        }

    };

    return (

        <div className="container py-5">

            <h2 className="text-white text-center mb-4">
                🚀 Upcoming IPOs
            </h2>

            <div className="row">

                {

                    ipos.length > 0 ?

                        ipos.map((ipo) => {

                            const app = applications.find(
                                a => a.ipoId === ipo.ipoId
                            );

                            return (

                                <div
                                    className="col-md-4 mb-4"
                                    key={ipo.ipoId}
                                >

                                    <div className="card shadow h-100 p-3">

                                        <h3>{ipo.companyName}</h3>

                                        <hr />

                                        <p>

                                            <b>Issue Price :</b><br />

                                            ₹ {ipo.priceBand}

                                        </p>

                                        <p>

                                            <b>Open Date :</b><br />

                                            {ipo.openDate}

                                        </p>

                                        <p>

                                            <b>Close Date :</b><br />

                                            {ipo.closeDate}

                                        </p>

                                        <p>

                                            <b>IPO Status :</b><br />

                                            {

                                                ipo.open ?

                                                    <span className="badge bg-success">

                                                        OPEN

                                                    </span>

                                                    :

                                                    <span className="badge bg-danger">

                                                        CLOSED

                                                    </span>

                                            }

                                        </p>

                                        {

                                            ipo.open &&

                                            <p>

                                                <b>

                                                    {ipo.daysLeft} Days Left

                                                </b>

                                            </p>

                                        }

                                        <p>

                                            <b>Application Status :</b>

                                            <br />

                                            {

                                                app ?

                                                    <span className={
                                                        app.status === "APPROVED"
                                                            ? "badge bg-success"
                                                            : app.status === "REJECTED"
                                                                ? "badge bg-danger"
                                                                : "badge bg-warning text-dark"
                                                    }>

                                                        {app.status}

                                                    </span>

                                                    :

                                                    <span className="badge bg-secondary">

                                                        NOT APPLIED

                                                    </span>

                                            }

                                        </p>

                                        <button

                                            className="btn btn-success w-100"

                                            disabled={!ipo.open || app}

                                            onClick={() => applyIPO(ipo)}

                                        >

                                            {

                                                app ?

                                                    "Already Applied"

                                                    :

                                                    "Apply IPO"

                                            }

                                        </button>

                                    </div>

                                </div>

                            );

                        })

                        :

                        <div className="text-center text-white">

                            <h3>No IPO Available</h3>

                        </div>

                }

            </div>

        </div>

    );

}

export default IPO;