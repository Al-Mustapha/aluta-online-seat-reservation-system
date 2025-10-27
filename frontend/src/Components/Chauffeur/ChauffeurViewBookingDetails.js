import {viewSelectedBookingDetails} from "../Client";
import {useParams} from "react-router-dom";
import {useEffect, useState} from "react";
import {Button} from "antd";

const ChauffeurViewBookingDetails = () => {

    const {bookingId} = useParams();

    const [payButtonVisible, setPayButtonVisible] = useState(false);

    const [booking, setBooking] = useState(
        {
            bookingId: "",
            bookingDate:"",
            bookingTime:"",
            payments: [],
            staff: [],
            students: []
        }
    )

    const bookingDetails = () => {
        viewSelectedBookingDetails(bookingId)
            .then(data => setBooking(data.data))
    }
    useEffect(()=> {
        bookingDetails()
    },[])

    const payNow = () => {

    }

    const printBooking = () => {
        window.print()
    }

    return(
        <>
            <div style={{marginTop:'50px'}}>
                <center><h1>RESERVATION DETAILS</h1></center>
                <table border="1" valign="left" align="center" cellPadding="10"
                       style={{textAlign:'left', borderColor:'black'}}>
                    <tbody>
                    <tr>
                        <td>Booking ID</td>
                        <td>{booking.bookingId}</td>
                    </tr>

                    <tr>
                        <td>User</td>
                        <td>{booking.staff.length>0 ? booking.staff[0].staffNumber
                            : booking.students.length>0 ?
                                booking.students[0].registrationNumber : 'Unknown'}</td>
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
                        <td>{booking.payments[0]?.reference || 'No reference'}</td>
                    </tr>
                    <tr>
                        <td>Payment Status</td>
                        <td>{booking.payments[0]?.status || 'No Status'}</td>
                    </tr>
                    </tbody>
                </table>
            </div>


        </>
    )
}
export default ChauffeurViewBookingDetails;