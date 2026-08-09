import "../styles/home.css";

function MarketOverview() {

    const data = [
        {name:"NIFTY 50",value:"25,350",change:"+0.82%"},
        {name:"SENSEX",value:"83,120",change:"+0.65%"},
        {name:"BANK NIFTY",value:"57,450",change:"-0.31%"}
    ];

    return(

        <div className="container mt-5">

            <h2 className="section-title">
                Market Overview
            </h2>

            <div className="row">

                {data.map((item,index)=>(

                    <div className="col-md-4 mb-4" key={index}>

                        <div className="card-dark p-4 text-center">

                            <h4>{item.name}</h4>

                            <h2>{item.value}</h2>

                            <h5 className={item.change.includes("-") ? "red":"green"}>
                                {item.change}
                            </h5>

                        </div>

                    </div>

                ))}

            </div>

        </div>

    );

}

export default MarketOverview;