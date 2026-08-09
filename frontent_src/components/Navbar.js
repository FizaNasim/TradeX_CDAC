import { Link } from "react-router-dom";
import { FaChartLine, FaSearch } from "react-icons/fa";
import "../styles/navbar.css";

function Navbar() {

  const token = localStorage.getItem("token");
  const role = localStorage.getItem("role");

  const handleLogout = () => {
    localStorage.clear();
    window.location.href = "/login";
  };

  return (
    <nav className="navbar navbar-expand-lg navbar-dark custom-navbar">

      <div className="container-fluid">

        <Link className="navbar-brand logo" to="/">
          <FaChartLine className="me-2" />
          TradeX
        </Link>

        <button
          className="navbar-toggler"
          type="button"
          data-bs-toggle="collapse"
          data-bs-target="#navbarContent"
        >
          <span className="navbar-toggler-icon"></span>
        </button>

        <div className="collapse navbar-collapse" id="navbarContent">

          <ul className="navbar-nav mx-auto">

            <li className="nav-item">
              <Link className="nav-link" to="/">Home</Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/market">Market</Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/ipo">IPO</Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/fno">F&O</Link>
            </li>

          </ul>

          <div className="search-box">

            <FaSearch className="search-icon" />

            <input
              type="text"
              placeholder="Search Stock..."
            />

          </div>
<div className="ms-4">

{token ? (

<>

{role==="ROLE_ADMIN" ? (

<Link to="/admin" className="btn btn-warning me-2">
Admin
</Link>

) : (

<Link to="/dashboard" className="btn btn-success me-2">
Dashboard
</Link>

)}

<button
className="btn btn-danger"
onClick={()=>{
localStorage.clear();
window.location.href="/";
}}
>
Logout
</button>

</>

) : (

<>

<Link to="/login" className="btn btn-outline-light me-2">
Login
</Link>

<Link to="/register" className="btn btn-success">
Register
</Link>

</>

)}

</div>

        </div>

      </div>

    </nav>
  );
}

export default Navbar;