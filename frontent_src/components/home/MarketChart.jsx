import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  Tooltip,
  Legend
} from "chart.js";

import { Line } from "react-chartjs-2";
import "./MarketChart.css";

ChartJS.register(
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  Tooltip,
  Legend
);

function MarketChart() {

  const data = {

    labels:["Mon","Tue","Wed","Thu","Fri","Sat","Sun"],

    datasets:[
      {
        label:"NIFTY 50",

        data:[24300,24500,24420,24750,24900,24820,25050],

        borderColor:"#22c55e",

        backgroundColor:"rgba(34,197,94,.15)",

        tension:.4,

        fill:true
      }
    ]
  };

  const options={

    responsive:true,

    plugins:{
      legend:{
        labels:{
          color:"white"
        }
      }
    },

    scales:{

      x:{
        ticks:{
          color:"white"
        }
      },

      y:{
        ticks:{
          color:"white"
        }
      }

    }

  };

  return(

    <div className="container my-5">

      <div className="chart-card">

        <h2 className="text-white mb-4">
          📈 Market Trend
        </h2>

        <Line
          data={data}
          options={options}
        />

      </div>

    </div>

  );

}

export default MarketChart;