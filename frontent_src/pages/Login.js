import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { login } from "../services/authService";
import "./Login.css";

function Login() {

  const navigate = useNavigate();

  const [form, setForm] = useState({
    email: "",
    password: ""
  });

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });
  };

 
    
    const handleSubmit = async (e) => {

  e.preventDefault();

  try {

    const response = await login(form);

    localStorage.setItem("token", response.data.token);
localStorage.setItem("role", response.data.role);
localStorage.setItem("userId", response.data.userId);
    alert("Login Successful");

    if (response.data.role === "ROLE_ADMIN") {
      navigate("/admin");
    } else {
      navigate("/dashboard");
    }

  } catch (error) {

    alert("Invalid Email or Password");
    console.log(error);

  }

};
  

  return (

    <div className="login-page">

      <div className="login-card">

        <h2>TradeX Login</h2>

        <form onSubmit={handleSubmit}>

          <input
            type="email"
            name="email"
            placeholder="Email"
            className="form-control mb-3"
            onChange={handleChange}
          />

          <input
            type="password"
            name="password"
            placeholder="Password"
            className="form-control mb-4"
            onChange={handleChange}
          />

          <button className="btn btn-success w-100">
            Login
          </button>

        </form>

      </div>

    </div>

  );

}

export default Login;