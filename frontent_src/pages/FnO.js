import "./FnO.css";


function FnO(){

return(

<div className="container py-5">


<h1 className="text-white mb-4 text-center">

📊 Futures & Options (F&O)

</h1>



<div className="row">



<div className="col-md-6 mb-4">


<div className="card shadow p-4 h-100">


<h3>
Futures
</h3>


<p>

Futures trading allows traders to buy or sell
stocks at a predetermined price on a future date.

</p>


<ul>

<li>High leverage</li>

<li>Contract based trading</li>

<li>Expiry date concept</li>

<li>Risk management required</li>

</ul>


<button className="btn btn-primary">

Explore Futures

</button>


</div>


</div>





<div className="col-md-6 mb-4">


<div className="card shadow p-4 h-100">


<h3>
Options
</h3>


<p>

Options give traders the right but not the
obligation to buy or sell an asset.

</p>


<ul>

<li>Call Option (CE)</li>

<li>Put Option (PE)</li>

<li>Strike Price</li>

<li>Premium based trading</li>

</ul>


<button className="btn btn-success">

Explore Options

</button>


</div>


</div>




</div>





<div className="card shadow p-4 mt-4">


<h3>
F&O Basics
</h3>


<table className="table table-dark">


<thead>

<tr>

<th>
Term
</th>

<th>
Meaning
</th>

</tr>

</thead>


<tbody>


<tr>

<td>
Lot Size
</td>

<td>
Minimum quantity of contract
</td>

</tr>



<tr>

<td>
Expiry
</td>

<td>
Contract closing date
</td>

</tr>




<tr>

<td>
Margin
</td>

<td>
Required trading amount
</td>

</tr>



<tr>

<td>
Strike Price
</td>

<td>
Price at which option is exercised
</td>

</tr>


</tbody>


</table>


</div>




</div>

);

}


export default FnO;