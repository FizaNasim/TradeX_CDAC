import { useEffect, useState } from "react";
import "./Market.css";
import { getAllStocks } from "../services/stockService";
import { useNavigate } from "react-router-dom";


function Market() {


const navigate = useNavigate();


const [search,setSearch] = useState("");

const [stocks,setStocks] = useState([]);

const [loading,setLoading] = useState(true);



useEffect(()=>{

loadStocks();

},[]);



const loadStocks = async()=>{


try{


const response = await getAllStocks();


setStocks(response.data);


setLoading(false);


}

catch(error){


console.log(error);


alert("Unable to load stocks");


setLoading(false);


}


};




const filteredStocks = stocks.filter((stock)=>

stock.companyName
?.toLowerCase()
.includes(search.toLowerCase())

);




if(loading){


return(

<div className="container py-5 text-white">

<h3>
Loading Stocks...
</h3>

</div>

);


}





return(

<div className="container py-5">


<h1 className="text-white mb-4">

📈 Stock Market

</h1>



<input

className="form-control market-search mb-4"

placeholder="Search Company..."

value={search}

onChange={(e)=>setSearch(e.target.value)}

/>



<div className="table-responsive">


<table className="table table-dark table-hover align-middle">


<thead>

<tr>

<th>
Company
</th>


<th>
Symbol
</th>


<th>
Price
</th>


<th>
Action
</th>


</tr>

</thead>



<tbody>


{

filteredStocks.length > 0 ?

filteredStocks.map((stock)=>(


<tr key={stock.stockId}>


<td>

{stock.companyName}

</td>



<td>

{stock.symbol}

</td>



<td>

₹ {stock.currentPrice}

</td>



<td>


<button

className="btn btn-success btn-sm me-2"

onClick={()=>


navigate("/trade",{

state:{
stock,
type:"BUY"
}

})


}

>

Buy

</button>



<button

className="btn btn-danger btn-sm"

onClick={()=>


navigate("/trade",{

state:{
stock,
type:"SELL"
}

})


}

>

Sell

</button>



</td>


</tr>


))

:

<tr>

<td colSpan="4" className="text-center">

No Stocks Found

</td>

</tr>


}



</tbody>


</table>


</div>



</div>


);


}


export default Market;