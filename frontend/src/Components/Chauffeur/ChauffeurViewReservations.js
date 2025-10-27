import {useNavigate, useParams} from "react-router-dom";
import {chauffeurFindActiveBookings, deleteBookingById, findStaffBookings, findStudentBookings} from "../Client";
import {Button, Table} from "antd";
import {useEffect, useState} from "react";

const ChauffeurViewReservations = () => {

    const {userId} = useParams();

    const [isDisabled, setIsDisabled] = useState(false);

    const [reservations, setReservations] = useState([]);

    const navigate = useNavigate();

    const fetchMethod = () => {
        chauffeurFindActiveBookings()
            .then(data => {
                setReservations(data.data)
                console.log(data.data)
            })
    }

    useEffect(()=>{
            fetchMethod();
    },[])


    const viewBookingDetails = (bookingId) => {
        navigate("/chauffeur/viewBookingDetails/ " + bookingId)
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
        { title: 'User', key:'user',
            render: (text, record) => {
                const user = record.staff.length>0 ? record.staff[0].staffNumber
                    : record.students.length>0 ?
                        record.students[0].registrationNumber : 'Unknown'
                return user;
            }},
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
                      style={{backgroundColor:'green',color:'white'}}>View</Button>
              </span>
            ),
        }

    ]

    return(
        <div style={{marginTop:'50px'}}>
            <center><h1>RESERVATIONS</h1></center>
            <center>
                <Table
                    dataSource={reservations}
                    columns={columns} name="reservations" rowKey="bookingId"
                    style={{width:'80%'}}
                ></Table>
            </center>
        </div>

    )
}

export default ChauffeurViewReservations;