import { BrowserRouter, Routes, Route } from "react-router-dom";

import Navbar from "./components/layout/Navbar";
import Footer from "./components/layout/Footer";

// Public Pages
import Home from "./pages/Home";
import Login from "./pages/Login";
import Register from "./pages/Register";
import Market from "./pages/Market";
import IPO from "./pages/IPO";
import FnO from "./pages/FnO";

// User Pages
import Dashboard from "./pages/Dashboard";
import Portfolio from "./pages/Portfolio";
import Orders from "./pages/Orders";
import Profile from "./pages/Profile";
import Trade from "./pages/Trade";

// Admin Pages
import AdminDashboard from "./pages/AdminDashboard";
import ManageUsers from "./pages/ManageUsers";
import ManageStocks from "./pages/ManageStocks";
import ManageTrades from "./pages/ManageTrades";
import ManageIPO from "./pages/ManageIPO";
import AdminOrders from "./pages/AdminOrders";
import AdminPortfolio from "./pages/AdminPortfolio";

// Security
import ProtectedRoute from "./utils/ProtectedRoute";

function App() {
    return (
        <BrowserRouter>

            <Navbar />

            <Routes>

                {/* PUBLIC */}

                <Route path="/" element={<Home />} />

                <Route path="/login" element={<Login />} />

                <Route path="/register" element={<Register />} />

                <Route path="/market" element={<Market />} />

                <Route path="/ipo" element={<IPO />} />

                <Route path="/fno" element={<FnO />} />


                {/* USER */}

                <Route
                    path="/dashboard"
                    element={
                        <ProtectedRoute role="ROLE_USER">
                            <Dashboard />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/portfolio"
                    element={
                        <ProtectedRoute role="ROLE_USER">
                            <Portfolio />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/orders"
                    element={
                        <ProtectedRoute role="ROLE_USER">
                            <Orders />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/profile"
                    element={
                        <ProtectedRoute role="ROLE_USER">
                            <Profile />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/trade"
                    element={
                        <ProtectedRoute role="ROLE_USER">
                            <Trade />
                        </ProtectedRoute>
                    }
                />


                {/* ADMIN */}

                <Route
                    path="/admin"
                    element={
                        <ProtectedRoute role="ROLE_ADMIN">
                            <AdminDashboard />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/users"
                    element={
                        <ProtectedRoute role="ROLE_ADMIN">
                            <ManageUsers />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/stocks"
                    element={
                        <ProtectedRoute role="ROLE_ADMIN">
                            <ManageStocks />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/ipo-admin"
                    element={
                        <ProtectedRoute role="ROLE_ADMIN">
                            <ManageIPO />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/trades"
                    element={
                        <ProtectedRoute role="ROLE_ADMIN">
                            <ManageTrades />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/admin-orders"
                    element={
                        <ProtectedRoute role="ROLE_ADMIN">
                            <AdminOrders />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/admin-portfolio"
                    element={
                        <ProtectedRoute role="ROLE_ADMIN">
                            <AdminPortfolio />
                        </ProtectedRoute>
                    }
                />

            </Routes>

            <Footer />

        </BrowserRouter>
    );
}

export default App;