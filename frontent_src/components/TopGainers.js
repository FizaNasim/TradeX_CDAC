import "../styles/home.css";

function TopGainers(){

const gainers=[
["Reliance","₹2945","+3.8%"],
["TCS","₹4120","+2.5%"],
["Infosys","₹1580","+2.1%"],
["HDFC","₹1960","+1.9%"]
];

return(

<div className="container mt-5">

<h2 className="section-title green">
Top Gainers
</h2>

<div className="row">

{gainers.map((stock,index)=>(

<div className="col-md-3 mb-4" key={index}>

<div className="card-dark p-4 text-center">

<h4>{stock[0]}</h4>

<h3>{stock[1]}</h3>

<h5 className="green">{stock[2]}</h5>

</div>

</div>

))}

</div>

</div>

);

}

export default TopGainers;