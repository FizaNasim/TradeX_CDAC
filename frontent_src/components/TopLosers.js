import "../styles/home.css";

function TopLosers(){

const losers=[
["Adani","₹2580","-2.3%"],
["Wipro","₹285","-1.8%"],
["ITC","₹490","-1.1%"],
["BPCL","₹310","-0.9%"]
];

return(

<div className="container mt-5">

<h2 className="section-title red">
Top Losers
</h2>

<div className="row">

{losers.map((stock,index)=>(

<div className="col-md-3 mb-4" key={index}>

<div className="card-dark p-4 text-center">

<h4>{stock[0]}</h4>

<h3>{stock[1]}</h3>

<h5 className="red">{stock[2]}</h5>

</div>

</div>

))}

</div>

</div>

);

}

export default TopLosers;