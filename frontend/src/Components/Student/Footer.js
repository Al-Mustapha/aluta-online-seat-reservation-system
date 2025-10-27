import React from "react";
import {Typography} from "antd";

const { Title, Paragraph } = Typography;


const Footer = () => {

    const styles = {
            footer: {
                backgroundColor: '#001529',
                color: 'white',
                textAlign: 'center',
                padding: '20px 0'
        }
    }

    return(
        <div id="footer" style={styles.footer}>
            <Title level={4} style={{ color: 'white' }}>
                Contact Us
            </Title>
            <Paragraph style={{ color: 'white' }}>
                Email: support@busbooking.com | Phone: +234 8124 7263 00
            </Paragraph>
            <Paragraph style={{ color: 'white' }}>
                &copy; {new Date().getFullYear()} Bus Booking. All Rights Reserved.
            </Paragraph>
        </div>
    )
}
export default Footer;