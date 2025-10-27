import {Link} from "react-scroll";
import React from "react";
import {Typography} from "antd";

const { Title } = Typography;

const Navbar = () => {
    const styles = {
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
            color: '#fff'},
    }

    return (

        <>
            <div style={styles.container}>
                {/* Header Section */}
                <div style={styles.header}>
                    <Title level={3} style={{ color: 'white', margin: 0 }}>
                        Bus Booking
                    </Title>
                    <div style={styles.menu}>
                        <Link to="home" smooth={true} duration={500} style={{ color: 'white', cursor: 'pointer' }}>
                            Home
                        </Link>
                        <Link to="services" smooth={true} duration={500} style={{ color: 'white', cursor: 'pointer' }}>
                            Services
                        </Link>
                        <Link to="about" smooth={true} duration={500} style={{ color: 'white', cursor: 'pointer' }}>
                            About Us
                        </Link>
                        <Link to="why-choose-us" smooth={true} duration={500} style={{ color: 'white', cursor: 'pointer' }}>
                            Why Choose Us
                        </Link>
                        <Link to="footer" smooth={true} duration={500} style={{ color: 'white', cursor: 'pointer' }}>
                            Contact Us
                        </Link>
                    </div>
                </div></div>
        </>
    )
};
export default Navbar;