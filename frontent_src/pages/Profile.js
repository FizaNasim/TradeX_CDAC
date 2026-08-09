import { useEffect, useState } from "react";
import api from "../api/api";
import "./Profile.css";

function Profile() {

    const [user, setUser] = useState({});
    const [summary, setSummary] = useState({});

    useEffect(() => {
        fetchProfile();
        fetchSummary();
    }, []);

    const fetchProfile = async () => {

        try {

            const response = await api.get("/users/profile");
            setUser(response.data);

        } catch (error) {

            console.log(error);

        }
    };

    const fetchSummary = async () => {

        try {

            const response = await api.get("/portfolio/summary");
            setSummary(response.data);

        } catch (error) {

            console.log(error);

        }
    };

    return (

        <div className="container py-5">

            <div className="profile-card">

                <h2>User Profile</h2>

                <hr />

                <p><strong>Name :</strong> {user.name}</p>

                <p><strong>Email :</strong> {user.email}</p>

                <p><strong>Mobile :</strong> {user.mobileNo}</p>

                <p><strong>PAN :</strong> {user.panNo}</p>

                <p><strong>Balance :</strong> ₹{user.balance}</p>

                <p><strong>Role :</strong> {user.role}</p>

                <hr />

                <h4>Portfolio Summary</h4>

                <p>
                    <strong>Current Balance :</strong> ₹
                    {summary.currentBalance ?? 0}
                </p>

                <p>
                    <strong>Total Investment :</strong> ₹
                    {summary.totalInvestment ?? 0}
                </p>

                <p>
                    <strong>Portfolio Value :</strong> ₹
                    {summary.portfolioValue ?? 0}
                </p>

                <p>
                    <strong>Profit / Loss :</strong>{" "}
                    <span
                        style={{
                            color:
                                (summary.profitLoss ?? 0) >= 0
                                    ? "green"
                                    : "red",
                            fontWeight: "bold"
                        }}
                    >
                        ₹{summary.profitLoss ?? 0}
                    </span>
                </p>

            </div>

        </div>

    );
}

export default Profile;