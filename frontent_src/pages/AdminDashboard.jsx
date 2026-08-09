import { useNavigate } from "react-router-dom";
import "./AdminDashboard.css";

function AdminDashboard() {

    const navigate = useNavigate();

    return (

        <div className="admin-dashboard-page">

            {/* Header */}

            <div className="admin-dashboard-header">

                <div>

                    <h1>Admin Control Center</h1>

                    <p>
                        Manage and monitor your TradeX platform
                    </p>

                </div>

                <div className="admin-status">
                    ● System Online
                </div>

            </div>


            {/* Admin Actions */}

            <div className="admin-dashboard-grid">


                {/* Stocks */}

                <div className="admin-dashboard-card stocks-card">

                    <div className="admin-card-icon">
                        📈
                    </div>

                    <h3>Stocks</h3>

                    <p>
                        Add and manage stock prices
                    </p>

                    <button
                        className="admin-btn green-btn"
                        onClick={() => navigate("/stocks")}
                    >
                        Manage Stocks
                    </button>

                </div>


                {/* IPO */}

                <div className="admin-dashboard-card ipo-card">

                    <div className="admin-card-icon">
                        🏦
                    </div>

                    <h3>IPO</h3>

                    <p>
                        Manage IPO listings and applications
                    </p>

                    <button
                        className="admin-btn blue-btn"
                        onClick={() => navigate("/ipo-admin")}
                    >
                        Manage IPO
                    </button>

                </div>


                {/* Users */}

                <div className="admin-dashboard-card users-card">

                    <div className="admin-card-icon">
                        👥
                    </div>

                    <h3>Users</h3>

                    <p>
                        View registered TradeX users
                    </p>

                    <button
                        className="admin-btn yellow-btn"
                        onClick={() => navigate("/users")}
                    >
                        View Users
                    </button>

                </div>


                {/* Trades */}

                <div className="admin-dashboard-card trades-card">

                    <div className="admin-card-icon">
                        📊
                    </div>

                    <h3>Trades</h3>

                    <p>
                        Monitor all buying and selling activities
                    </p>

                    <button
                        className="admin-btn red-btn"
                        onClick={() => navigate("/trades")}
                    >
                        Trade Monitoring
                    </button>

                </div>


            </div>


            {/* Admin Information */}

            <div className="admin-info-panel">

                <div>

                    <h2>
                        TradeX Administration
                    </h2>

                    <p>
                        Use the administration panel to control
                        stocks, IPO listings, users and trading
                        activities.
                    </p>

                </div>


                <div className="admin-quick-actions">

                    <button
                        onClick={() => navigate("/stocks")}
                    >
                        Stock Control
                    </button>

                    <button
                        onClick={() => navigate("/ipo-admin")}
                    >
                        IPO Control
                    </button>

                    <button
                        onClick={() => navigate("/users")}
                    >
                        User Management
                    </button>

                    <button
                        onClick={() => navigate("/trades")}
                    >
                        Trade Records
                    </button>

                </div>

            </div>

        </div>

    );
}

export default AdminDashboard;