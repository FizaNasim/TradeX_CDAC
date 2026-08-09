import { useState } from "react";
import "./Register.css";
import { register } from "../services/authService";
import { useNavigate } from "react-router-dom";

function Register() {
  const navigate = useNavigate();

 const [form, setForm] = useState({
  name: "",
  email: "",
  password: "",
  mobileNo: "",
  panNo: "",
  aadharNo: ""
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

        await register(form);

        alert("Registration Successful");

        navigate("/login");

    } catch (error) {

        console.log(error);

        if (error.response && error.response.data) {

            const errors = error.response.data;

            let message = "";

            Object.values(errors).forEach((err) => {
                message += err + "\n";
            });

            alert(message);

        } else {

            alert("Something went wrong. Please try again.");

        }

    }

};
  return (

    <div className="register-page">

      <div className="register-card">

        <h2>Create TradeX Account</h2>

        <p>Get ₹20,000 Virtual Balance</p>

        <form onSubmit={handleSubmit}>

          <input
            type="text"
            name="name"
            placeholder="Full Name"
            className="form-control mb-3"
            value={form.name}
            onChange={handleChange}
          />

          <input
            type="email"
            name="email"
            placeholder="Email"
            className="form-control mb-3"
            value={form.email}
            onChange={handleChange}
          />

          <input
            type="password"
            name="password"
            placeholder="Password"
            className="form-control mb-3"
            value={form.password}
            onChange={handleChange}
          />

            <input
           type="text"
         name="mobileNo"
          placeholder="Mobile Number"
        className="form-control mb-3"
          value={form.mobileNo}
         onChange={handleChange}
        />

          <input
  type="text"
  name="panNo"
  placeholder="PAN Number"
  className="form-control mb-3"
  value={form.panNo}
  onChange={handleChange}
/>

         <input
  type="text"
  name="aadharNo"
  placeholder="Aadhaar Number"
  className="form-control mb-3"
  value={form.aadharNo}
  onChange={handleChange}
/>

          <label className="text-light mb-2">
            Upload PAN
          </label>

          <input
            type="file"
            className="form-control mb-3"
          />

          <label className="text-light mb-2">
            Upload Aadhaar
          </label>

          <input
            type="file"
            className="form-control mb-3"
          />

          <label className="text-light mb-2">
            Upload Signature
          </label>

          <input
            type="file"
            className="form-control mb-4"
          />

          <button className="btn btn-success w-100">
            Register
          </button>

        </form>

      </div>

    </div>

  );

}

export default Register;