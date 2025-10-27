import {useEffect, useState} from "react";
import {bookABus, viewSelectedBusDetails} from "../Client";
import {useNavigate, useParams} from "react-router-dom";
import {Button, Table} from "antd";

const ViewBusDetails = () => {

    const [bus, setBus] = useState([]);

    const [bookingId, setBookingId] = useState("");
    const [bookingDate, setBookingDate] = useState("");
    const [bookingTime, setBookingTime] = useState("");
    // const [patient, setPatient] = useState(null);
    const [payments, setPayments] = useState(null);

    const [booking, setBooking] = useState(
        {
            bookingId: "",
            bookingDate:"",
            bookingTime:"",
            payments: null
        }
    )

    const {busNumber} = useParams();

    const navigate = useNavigate();

    const fetchBusDetails = () => {
        viewSelectedBusDetails(busNumber)
            .then(data => {
                setBus(data.data)
                console.log(data)
            })
            .catch(error => console.log(error))
    }

    useEffect(()=> {
        fetchBusDetails()
    },[])

    const book = () => {

        let bookingId = null;

        bookABus(busNumber)
            .then(data => {
                bookingId = data.data.bookingId
                setBooking(data.data)
                setBookingId(data.data.bookingId)
                setBookingDate(data.data.bookingDate)
                setBookingTime(data.data.bookingTime)
                setPayments(data.data.payments)
                console.log(data.data)
                navigate("/bus/payForBooking/" + bookingId)
            })
            .catch(error => console.log(error))
    }

    return(
        <>
            <div style={{marginTop:'50px'}}>
                <center><h1>BUS DETAILS</h1></center>
                <table border="1" valign="left" align="center" cellPadding="10"
                       style={{textAlign:'left', borderColor:'black'}}>
                    <tbody>
                    <tr>
                        <td>busNumber</td>
                        <td>{bus.busNumber}</td>
                    </tr>

                    <tr>
                        <td>Vacancy</td>
                        <td>{bus.vacancy}</td>
                    </tr>

                    <tr>
                        <td>Campus Available</td>
                        <td>{bus.campusAvailable}</td>
                    </tr>
                    </tbody>
                </table>
                <br></br>
                <Button style={{width:'100px', backgroundColor:'green',color:'white'}}
                        onClick={book}
                >BOOK NOW</Button>
            </div>
        </>
    )
}
export default ViewBusDetails;