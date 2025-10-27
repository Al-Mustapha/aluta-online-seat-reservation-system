import {useNavigate, useParams} from "react-router-dom";
import {deleteBookingById, findStaffBookings, findStudentBookings} from "../Client";
import {Button, Table} from "antd";
import {useEffect, useState} from "react";

const StudentBookings = () => {

    const {userId} = useParams();
    const [isDisabled, setIsDisabled] = useState(false);

    const [bookings, setBookings] = useState([]);

    const navigate = useNavigate();

    const fetchMethod = () => {
    // if (localStorage.getItem("role") ==="STUDENT") {
        findStudentBookings(userId)
            .then(data => {
                setBookings(data.data)
                console.log(data.data)
            })
    // }
    // else if (localStorage.getItem("role") ==="STUDENT") {
    //     findStaffBookings()
    //         .then(data => console.log(data))
    // }

    }

    useEffect(()=>{
        if (userId != null)
            fetchMethod();
    },[userId])


    const viewBookingDetails = (bookingId) => {
        navigate("/student/viewBookingDetails/ " + bookingId)
    }
    const deleteSelectedBooking = (bookingId) => {
        deleteBookingById(bookingId)
            .then(data=>fetchMethod())
    }

    const columns = [{
        title:'Booking ID',
        dataIndex:'bookingId',
        key:'bookingId'
    },
        {
            title:'Reference',
            dataIndex:'reference',
            key:'reference',
            render: (_, record) => {
                return (record?.payments && record.payments.length > 0)
                    ? record.payments[0].reference
                    : 'Nil';
            }
        },
        {
            title:'Date',
            dataIndex:'bookingDate',
            key:'bookingDate'
        },
        {
            title:'Time',
            dataIndex:'bookingTime',
            key:'bookingTime'
        },
        {
            title:'Payment Status',
            dataIndex:'status',
            key:'status',
            render: (_, record) => {
                return (record?.payments && record.payments.length > 0)
                    ? record.payments[0].status
                    : 'No status';
        }
        },
        {
            title:'Action',
            dataIndex:'action',
            key:'action',
            render: (text, record) => (
                <span>
                  <Button onClick={() => viewBookingDetails(record?.bookingId)}
                      disabled={isDisabled}
                      style={{backgroundColor:'green',color:'white'}}>View</Button> | <Button
                    onClick={() => deleteSelectedBooking(record?.bookingId)}
                    style={{backgroundColor:'red',color:'white'}}>Delete</Button>
              </span>
            ),
        }

    ]

    return(
        <div style={{marginTop:'50px'}}>
            <center><h1>RESERVATIONS</h1></center>
            <center>
                <Table
                    dataSource={bookings}
                    columns={columns} name="bookings" rowKey="bookingId"
                    style={{width:'80%'}}
                ></Table>
            </center>
        </div>

    )
}

export default StudentBookings;