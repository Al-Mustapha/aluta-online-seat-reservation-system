import {viewSelectedBookingDetails} from "../Client";
import {useParams} from "react-router-dom";
import {useEffect, useState} from "react";
import {Button} from "antd";

const ViewStaffBookingDetails = () => {

    const {bookingId} = useParams();

    const [activeReservations, setActiveReservations] = useState({
        students: null,
        staff: null,
        buses: null
    })

    const [payButtonVisible, setPayButtonVisible] = useState(false);

    const [booking, setBooking] = useState(
        {
            bookingId: "",
            bookingDate:"",
            bookingTime:"",
            payments: []
        }
    )

    const bookingDetails = () => {
        viewSelectedBookingDetails(bookingId)
            .then(data => setBooking(data.data))
    }
    useEffect(()=> {
        bookingDetails()
    },[])

    if (booking.payments[0].status=="Not_paid" || booking.payments[0].status=="Not Status") {
        // setPayButtonVisible(true);
    }

    const payNow = () => {

    }

    const printBooking = () => {
        // print()
    }

    return(
        <>
            <div style={{marginTop:'50px'}}>
                <center><h1>BOOKING DETAILS</h1></center>
                <table border="1" valign="left" align="center" cellPadding="10"
                       style={{textAlign:'left', borderColor:'black'}}>
                    <tbody>
                    <tr>
                        <td>Booking ID</td>
                        <td>{booking.bookingId}</td>
                    </tr>

                    <tr>
                        <td>Booking Date</td>
                        <td>{booking.bookingDate}</td>
                    </tr>

                    <tr>
                        <td>Booking Time</td>
                        <td>{booking.bookingTime}</td>
                    </tr>
                    <tr>
                        <td>Payment Reference</td>
                        <td>{booking?.payments[0]?.reference || 'No reference'}</td>
                    </tr>
                    <tr>
                        <td>Payment Status</td>
                        <td>{booking?.payments[0]?.status || 'No status'}</td>
                    </tr>
                    </tbody>
                </table>
                <br></br>
                <Button style={{width:'100px', backgroundColor:'green',color:'white'}}
                        onClick={payNow}
                        disabled={payButtonVisible}
                >PAY NOW</Button> | <Button style={{width:'100px', backgroundColor:'green',color:'white'}}
                                            onClick={printBooking}
            >PRINT</Button>
            </div>


        </>
    )
}
export default ViewStaffBookingDetails;