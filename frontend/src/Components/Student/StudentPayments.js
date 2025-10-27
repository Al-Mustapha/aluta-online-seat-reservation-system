import {useNavigate, useParams} from "react-router-dom";
import {deletePaymentById, deletePaymentId, viewStudentPayments} from "../Client";
import {Button, Table} from "antd";
import {useEffect, useState} from "react";

const StudentPayments = () => {

    const {userId} = useParams();
    const [isDisabled, setIsDisabled] = useState(false);

    const [payments, setPayments] = useState([]);

    const navigate = useNavigate();

    const fetchMethod = () => {
        viewStudentPayments(userId)
            .then(data => {
                setPayments(data.data)
                console.log(data.data)
            })
    }

    useEffect(()=>{
        if (userId != null)
            fetchMethod();
    },[userId])


    const viewPaymentDetails = (id) => {
        navigate("/student/viewPaymentDetails/ " + id)
    }
    const deleteSelectedPayment = (id) => {
        deletePaymentById(id)
            .then(data=> fetchMethod())
    }

    const columns = [{
        title:'Payment ID',
        dataIndex:'id',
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
            title:'Amount',
            dataIndex:'amount',
            key:'amount'
        },
        {
            title:'Date',
            dataIndex:'paymentDate',
            key:'paymentDate'
        },
        {
            title:'Time',
            dataIndex:'paymentTime',
            key:'paymentTime'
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
                  <Button onClick={() => viewPaymentDetails(record?.id)}
                          disabled={isDisabled}
                          style={{backgroundColor:'green',color:'white'}}>View</Button> | <Button
                    onClick={() => deleteSelectedPayment(record?.id)}
                    style={{backgroundColor:'red',color:'white'}}>Delete</Button>
              </span>
            ),
        }

    ]

    return(
        <div style={{marginTop:'50px'}}>
            <center><h1>PAYMENTS</h1></center>
            <center>
                <Table
                    dataSource={payments}
                    columns={columns} name="payments" rowKey="id"
                    style={{width:'80%'}}
                ></Table>
            </center>
        </div>

    )
}

export default StudentPayments;