import {useLocation, useNavigate, useParams} from "react-router-dom";
import {useEffect, useState} from "react";
import {payForBooking, viewSelectedBookingDetails} from "../Client";
import {Button} from "antd";


const Payment = () => {

    const {bookingId} = useParams();

    const [booking, setBooking] = useState([])

    const userId = localStorage.getItem("userId")

    const navigate = useNavigate();

    const fetchBookingDetails = () => {
        viewSelectedBookingDetails(bookingId)
            .then(data => {
                setBooking(data.data)
                console.log(data)
            })
            .catch(error => console.log(error))
    }

    useEffect(()=> {
        fetchBookingDetails()
    },[])

    const [checkout, setCheckout] = useState({
        access_code: "",
        authorization_url: "",
        reference: ""
    });

    const payNow = () => {
        payForBooking(bookingId)
            .then(data => setCheckout(data.data))

        console.log(checkout)
    }

    if (checkout.message == "Authorization URL created"){
        window.location.href=checkout.data.authorization_url
    }

    const location = useLocation();

    // useEffect(() => {
    //     const searchParams = new URLSearchParams(location.search);
    //     const status = searchParams.get('status'); // This could be 'success', 'failed', etc.
    //
    //     if (status === 'success') {
    //         // Navigate to success page
    //         navigate('/payment-success');
    //     } else {
    //         // Navigate to failure page
    //         navigate('/payment-failure');
    //     }
    // }, [location, navigate]);

    return(
        <div style={{marginTop:'50px'}}>
            <center><h1>BOOKING DETAILS</h1></center>
            <table border="1" valign="left" align="center" cellPadding="10" style={{textAlign:'left', borderColor:'black'}}>
                <tbody>
                <tr>
                    <td>bookingId</td>
                    <td>{bookingId}</td>
                </tr>

                <tr>
                    <td>USER</td>
                    <td>{userId}</td>
                </tr>
                <tr>
                    <td>PAYMENT STATUS</td>
                    <td>Not Paid</td>
                </tr>
                </tbody>
            </table>
            <br></br>
            <Button style={{width:'100px', backgroundColor:'green',color:'white'}}
                    onClick={payNow}
            >PAY NOW</Button>  <Button style={{width:'100px', backgroundColor:'red',color:'white'}}>EDIT</Button>
        </div>
    )
}
export default Payment;