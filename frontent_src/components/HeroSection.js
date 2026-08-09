import { Link } from "react-router-dom";
import { FaArrowTrendUp } from "react-icons/fa6";
import "../styles/home.css";

function HeroSection() {
    return (

        <section className="hero-section">

            <div className="hero-left">

                <h5 className="hero-tag">
                    India's Virtual Stock Trading Platform
                </h5>

                <h1>
                    Learn Investing
                    <br />
                    Without Risk
                </h1>

                <p>
                    Practice stock trading using ₹20,000 virtual money.
                    Buy stocks, apply IPOs, manage portfolio and learn
                    investing without risking real money.
                </p>

                <div className="hero-buttons">

                    <Link to="/register" className="btn btn-success btn-lg">
                        Start Trading
                    </Link>

                    <Link to="/market" className="btn btn-outline-light btn-lg ms-3">
                        Explore Market
                    </Link>

                </div>

            </div>

            <div className="hero-right">

                <div className="chart-card">

                    <FaArrowTrendUp
                        size={120}
                        color="#22C55E"
                    />

                    <h3 className="mt-3">
                        +18.54%
                    </h3>

                    <p>Portfolio Growth</p>

                </div>

            </div>

        </section>

    );
}

export default HeroSection;