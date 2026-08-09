import React from "react";
import { Link, useNavigate } from "react-router-dom";
import { FaChartLine, FaSearch } from "react-icons/fa";
import "./Navbar.css";

function Navbar() {

  const navigate = useNavigate();

  const token = localStorage.getItem("token");

  const handleLogout = () => {

    localStorage.removeItem("token");

    alert("Logout Successful");

    navigate("/login");

  };


  return (
    <nav className="navbar navbar-expand-lg navbar-dark tradex-navbar">

      <div className="container">

        <Link className="navbar-brand logo" to="/">
          <FaChartLine className="me-2" />
          TradeX
        </Link>


        <button
          className="navbar-toggler"
          data-bs-toggle="collapse"
          data-bs-target="#navMenu"
        >
          <span className="navbar-toggler-icon"></span>
        </button>


        <div className="collapse navbar-collapse" id="navMenu">


          <ul className="navbar-nav mx-auto">

            <li className="nav-item">
              <Link className="nav-link" to="/">
                Home
              </Link>
            </li>


            <li className="nav-item">
              <Link className="nav-link" to="/market">
                Market
              </Link>
            </li>


            <li className="nav-item">
              <Link className="nav-link" to="/ipo">
                IPO
              </Link>
            </li>


            <li className="nav-item">
              <Link className="nav-link" to="/fno">
                F&O
              </Link>
            </li>


            {token && (
              <>
                <li className="nav-item">
                  <Link className="nav-link" to="/dashboard">
                    Dashboard
                  </Link>
                </li>


                <li className="nav-item">
                  <Link className="nav-link" to="/portfolio">
                    Portfolio
                  </Link>
                </li>


                <li className="nav-item">
                  <Link className="nav-link" to="/orders">
                    Orders
                  </Link>
                </li>
              </>
            )}

          </ul>



          <div className="search-box me-3">

            <FaSearch />

            <input
              type="text"
              placeholder="Search Stocks..."
            />

          </div>



          {!token ? (

            <>
              <Link 
                className="btn btn-outline-light me-2" 
                to="/login"
              >
                Login
              </Link>


              <Link 
                className="btn btn-success" 
                to="/register"
              >
                Register
              </Link>
            </>

          ) : (

            <button
              className="btn btn-danger"
              onClick={handleLogout}
            >
              Logout
            </button>

          )}


        </div>

      </div>

    </nav>
  );
}

export default Navbar;