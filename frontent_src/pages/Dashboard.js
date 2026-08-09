import { useEffect, useState } from "react";
import api from "../api/api";
import "./Dashboard.css";
import {
FaWallet,
FaChartLine,
FaArrowTrendUp,
FaClock
} from "react-icons/fa6";

function Dashboard(){

const [user,setUser]=useState({});
const [portfolio,setPortfolio]=useState([]);
const [orders,setOrders]=useState([]);

useEffect(()=>{

loadData();

},[]);

const loadData=async()=>{

try{

const userRes=await api.get("/users/profile");

setUser(userRes.data);

const portRes=await api.get("/portfolio/user/1");

setPortfolio(portRes.data);

const orderRes=await api.get("/trades/my");

setOrders(orderRes.data);

}
catch(err){

console.log(err);

}

};

return(

<div className="container py-5">

<h2 className="text-white mb-4">

Welcome {user.name}

</h2>

<div className="row">

<div className="col-md-3">

<div className="dashboard-card">

<FaWallet className="dashboard-icon"/>

<h3>₹{user.balance}</h3>

<p>Balance</p>

</div>

</div>

<div className="col-md-3">

<div className="dashboard-card">

<FaChartLine className="dashboard-icon"/>

<h3>{portfolio.length}</h3>

<p>Holdings</p>

</div>

</div>

<div className="col-md-3">

<div className="dashboard-card">

<FaArrowTrendUp className="dashboard-icon"/>

<h3>{orders.length}</h3>

<p>Total Trades</p>

</div>

</div>

<div className="col-md-3">

<div className="dashboard-card">

<FaClock className="dashboard-icon"/>

<h3>{orders.length}</h3>

<p>Total Orders</p>

</div>

</div>

</div>

</div>

);

}

export default Dashboard;