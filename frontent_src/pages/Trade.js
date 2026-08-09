import { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import api from "../api/api";
import "./Trade.css";


function Trade(){


const location = useLocation();

const navigate = useNavigate();


const stock = location.state?.stock;

const selectedType = location.state?.type || "BUY";



const [form,setForm] = useState({

type:selectedType,

quantity:1,

price:stock?.currentPrice || ""

});





const handleChange=(e)=>{


setForm({

...form,

[e.target.name]:e.target.value

});


};







const handleSubmit=async(e)=>{


e.preventDefault();



if(!stock){

alert("Stock not selected");

return;

}




try{


const tradeData = {

    stockId: stock.stockId,

    tradeType: form.type,

    quantity: Number(form.quantity),

    price: Number(form.price)

};

await api.post("/trades",tradeData);

alert("Trade Successful");

navigate("/orders");

}

catch(error){


console.log(error);


alert(

error.response?.data?.message ||

"Trade Failed"

);


}



};







return(


<div className="container py-5">


<div className="card p-4 shadow">



<h2>

{form.type} - {stock?.companyName}

</h2>



<p>

Current Price:
₹ {stock?.currentPrice}

</p>



<form onSubmit={handleSubmit}>


<select

className="form-control mb-3"

name="type"

value={form.type}

onChange={handleChange}

>


<option value="BUY">

BUY

</option>


<option value="SELL">

SELL

</option>


</select>





<input

className="form-control mb-3"

type="number"

name="quantity"

min="1"

value={form.quantity}

onChange={handleChange}

/>





<input

className="form-control mb-3"

type="number"

name="price"

value={form.price}

onChange={handleChange}

/>





<h5>

Total Amount : ₹ {Number(form.quantity)*Number(form.price)}

</h5>





<button

className="btn btn-success w-100"

>

Execute Trade

</button>




</form>



</div>



</div>


);


}



export default Trade;