import React from 'react';
import { Link } from 'react-scroll';
import Footer from "./Footer";
import {useNavigate, useParams} from "react-router-dom";
import {Select} from "antd";
import {Option} from "antd/es/mentions";

const LandingPage = () => {

    const navigate = useNavigate();

    const {userId} = useParams();

    const styles = {
        container: {
            fontFamily: 'Arial, sans-serif',
        },
        header: {
            position: 'fixed',
            top: 0,
            width: '100%',
            backgroundColor: '#001529',
            zIndex: 100,
            padding: '20px 50px',
            display: 'flex',
            justifyContent: 'space-between',
            alignItems: 'center',
        },
        menu: {
            display: 'flex',
            gap: '20px',
            color: '#fff',
        },
        section: {
            minHeight: '200px',
            padding: '100px 50px',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'space-between',
        },
        textSection: {
            width: '50%',
        },
        imageSection: {
            width: '50%',
            textAlign: 'center',
        },
        heroSection: {
            backgroundColor: '#f0f2f5',
            paddingTop: '150px',
        },
        image: {
            width: '90%',
            borderRadius: '10px',
        },
        servicesSection: {
            backgroundColor: '#fff',
        },
        aboutUsSection: {
            backgroundColor: '#e6f7ff',
        },
        whyChooseUsSection: {
            backgroundColor: '#fff',
        },
        button: {
            marginTop: '20px',
            padding: '10px 30px',
            fontSize: '1.2rem',
            backgroundColor: '#1890ff',
            border: 'none',
            color: 'white',
            cursor: 'pointer',
        },
        footer: {
            backgroundColor: '#001529',
            color: 'white',
            textAlign: 'center',
            padding: '20px 0',
        },
        title: {
            fontSize: '2rem',
            fontWeight: 'bold',

        },
        paragraph: {
            fontSize: '1rem',
            lineHeight: '1.5',
        },
    };

    const viewAllAvailableBuses = () => {
        navigate("/availableBuses")
    }

    const viewUserBookings = () => {
    if (localStorage.getItem("role") ==="STUDENT") {
        navigate("/student/viewBookings/" + userId)
    }
    else if (localStorage.getItem("role") ==="STAFF") {
        navigate("/staff/viewBookings/" + userId)
    }
    }

    const viewUserPayments = () => {
        if (localStorage.getItem("role") ==="STUDENT") {
            navigate("/student/viewPayments/" + userId)
        }
        else if (localStorage.getItem("role") ==="STAFF") {
            navigate("/staff/viewPayments/" + userId)
        }
    }

    const logout = () => {
        localStorage.clear();
        navigate("/login")
    }

    return (


        <div style={styles.container}>
            <div style={styles.header}>
                <div style={{alignItems:'center'}}>
                    <img src="/images/abu logo.jpg" width="50px" height="50px"/>
                      <strong style={{fontSize: '2rem',
                          fontWeight: 'bold', color:'white'}}>ALUTA</strong></div>
                <div style={styles.menu}>
                    <Link to="home" smooth={true} duration={500} style={{color: 'white', cursor: 'pointer'}}>
                        Home
                    </Link>
                    <Link to="services" smooth={true} duration={500} style={{color: 'white', cursor: 'pointer'}}>
                        Services
                    </Link>
                    <Link to="about" smooth={true} duration={500} style={{color: 'white', cursor: 'pointer'}}>
                        About Us
                    </Link>
                    <Link to="why-choose-us" smooth={true} duration={500} style={{color: 'white', cursor: 'pointer'}}>
                        Why Choose Us
                    </Link>
                    <Link to="footer" smooth={true} duration={500} style={{color: 'white', cursor: 'pointer'}}>
                        Contact Us
                    </Link>
                    <select style={{color: 'black', cursor: 'pointer'}}>
                        <option >Welcome, {userId}</option>
                        <option onClick={viewUserBookings}>Bookings</option>
                        <option onClick={viewUserPayments}>Payments</option>
                        <option onClick={logout}>Logout</option>
                    </select>
                    <strong>| | |</strong>
                </div>
            </div>

            <div id="home" style={{...styles.section, ...styles.heroSection}}>
                <div style={styles.textSection}>
                    <div style={styles.title}>Welcome to ABU ALUTA Seat Reservation System</div>
                    <p style={styles.paragraph}>
                        Book your bus tickets anytime, anywhere with ease. Safe, affordable, and reliable travel
                        solutions.
                    </p>
                        <button style={styles.button}
                        onClick={viewAllAvailableBuses}
                        >See Available Buses</button>
                </div>
                <div style={styles.imageSection}>
                    <img src="/images/bus.png" alt="Bus Travel" style={styles.image}/>
                </div>
            </div>

            <div id="services" style={{...styles.section, ...styles.servicesSection}}>
                <div style={styles.imageSection}>
                    <img src="/images/busService.jpg" alt="Bus Services" style={styles.image}/>
                </div>
                <div style={styles.textSection}>
                    <div style={styles.title}>Our Services</div>
                    <p style={styles.paragraph}>
                        We provide a wide range of travel services including comfortable bus rides, online ticket
                        booking, 24/7
                        customer support, easy cancellations & refunds, and more.
                    </p>
                </div>
            </div>

            <div id="about" style={{...styles.section, ...styles.aboutUsSection}}>
                <div style={styles.textSection}>
                    <div style={styles.title}>About Us</div>
                    <p style={styles.paragraph}>
                        We are a leading bus booking platform offering convenient and affordable travel options across
                        the country.
                        Our platform ensures a seamless experience from booking to arrival, ensuring your journey is as
                        comfortable as possible.
                    </p>
                </div>
                <div style={styles.imageSection}>
                    <img src="/images/abousus.jpg" alt="About Us" style={styles.image}/>
                </div>
            </div>

            {/* Why Choose Us Section */}
            <div id="why-choose-us" style={{...styles.section, ...styles.whyChooseUsSection}}>
                <div style={styles.imageSection}>
                    <img src="/images/whychooseus.jpg" alt="Why Choose Us" style={styles.image}/>
                </div>
                <div style={styles.textSection}>
                    <div style={styles.title}>Why Choose Us?</div>
                    <p style={styles.paragraph}>
                        We stand out by offering affordable prices, comfortable buses, on-time departures, and a
                        nationwide
                        network. Your comfort and satisfaction are our priority.
                    </p>
                </div>
            </div>

            <Footer></Footer>
        </div>
    );
};
export default LandingPage;
