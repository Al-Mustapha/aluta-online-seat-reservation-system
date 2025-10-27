import React, { Component } from 'react';
import {Layout, Menu, Table, Button, Card, Row, Col, Popconfirm, message, Modal, Form, Input, Select} from 'antd';
import {
    UserOutlined,
    DashboardOutlined,
    HistoryOutlined, CarOutlined, UserSwitchOutlined, LogoutOutlined,
} from '@ant-design/icons';
import axios from 'axios';
import {
    deleteChauffeurByChauffeurNumber,
    deleteStaffByStaffNumber,
    deleteStudentByRegistrationNumber, editBus,
    findActiveBookings, findAllChauffeur,
    findAllStaff,
    findAllStudents,
    findCancelledBookings, findPayments,
    viewAllBuses
} from "../Client";
import Logout from "../Logout";

const { Header, Content, Sider } = Layout;
const {SubMenu} = Menu;

class AdminDashboard extends Component {
    state = {
        selectedKey: 'dashboard',
        users: [],
        buses: [],
        allStudents: [],
        allStaff: [],
        allChauffeur: [],
        activeReservations: [],
        allPayments: [],
        cancelledReservations: [],
        editingBus: null,
        modalVisible: false,
        busForm: {
            busCapacity:"",vacancy:"", available: "",campusAvailable:"",chauffeur:""
        }
    };

    componentDidMount() {
        this.fetchBuses();
        this.fetchActiveReservations();
        this.fetchCancelledReservations();
        this.fetchStudents();
        this.fetchStaff();
        this.fetchChauffeurs();
        this.fetchPayments();
    }

    fetchStudents = () => {
        findAllStudents()
            .then((response) => {
            this.setState({ allStudents: response.data })
        });
    };
    fetchStaff = () => {
        findAllStaff()
            .then((response) => {
                this.setState({ allStaff: response.data });
            });
    };

    fetchChauffeurs = () => {
        findAllChauffeur()
            .then((response) => {
                this.setState({ allChauffeur: response.data });
            });
    };

    fetchBuses = () => {
        viewAllBuses()
            .then((response) => {
            this.setState({ buses: response.data });
        });
    };

    fetchActiveReservations = () => {
        findActiveBookings()
            .then((response) => {
            this.setState({ activeReservations: response.data })
        });
    };

    fetchPayments = () => {
        findPayments()
            .then((response) => {
                this.setState({ allPayments: response.data })
            });
    };

    fetchCancelledReservations = () => {
        findCancelledBookings()
            .then((response) => {
                this.setState({ cancelledReservations: response.data });
            });
    };

    deleteStudent = (registrationNumber) => {
        deleteStudentByRegistrationNumber(registrationNumber)
            .then(() => {
            message.success('Student deleted').then(r => console.log(r));
            this.setState({
                allStudents: this.state.allStudents.filter((student) => student.registrationNumber !== registrationNumber),
            });
        });
    };

    deleteStaff = (staffNumber) => {
        deleteStaffByStaffNumber(staffNumber)
            .then(() => {
                message.success('Staff deleted').then(r => console.log(r));
                this.setState({
                    allStaff: this.state.allStaff.filter((staff) => staff.staffNumber !== staffNumber),
                });
            });
    };

    deleteChauffeur = (chauffeurNumber) => {
        deleteChauffeurByChauffeurNumber(chauffeurNumber)
            .then(() => {
                message.success('Chauffeur deleted').then(r => console.log(r));
                this.setState({
                    allChauffeur: this.state.allChauffeur.filter((chauffeur) => chauffeur.chauffeurNumber !== chauffeurNumber),
                });
            });
    };

    editBus = (record) => {
        this.setState({
            editingBus: record.busNumber,
            busForm: {
                busCapacity: record.busCapacity,
                vacancy: record.vacancy,
                available: record.available,
                campusAvailable: record.campusAvailable,
                chauffeur: record.chauffeur
            },
            modalVisible: true
        })
    };

    handleFormChange = (e) => {
        const {name, value} = e.target;
        this.setState((prevState) => ({
                busForm: {
                    ...prevState.busForm,
                    [name]: value,
                },
            }
        ))};

    handleSaveBus = () => {
        const {editingBus, busForm} = this.state;
        console.log(busForm)
        editBus(editingBus, busForm).then(() => {
            message.success("Bus updated successfully.");
            this.setState((prevState) => ({
                buses: prevState.buses.map((bus) =>
                bus.busNumber === editingBus ? {...bus, ...busForm} : bus),
                modalVisible: false,
                editingBus: null,
                busForm: {busCapacity:"",vacancy:"", available: "",campusAvailable:"",chauffeur:null}
            }))
        })
    }

    renderContent = () => {
        const { users, buses, activeReservations, cancelledReservations, allStudents, allStaff, allChauffeur, allPayments } = this.state;

        switch (this.state.selectedKey) {
            case 'dashboard':
                return (
                    <div>
                        <Row gutter={16}>
                            <Col span={8}>
                                <Card title="Total Students" bordered={false}>
                                    {allStudents.length} Students
                                </Card>
                            </Col>
                            <Col span={8}>
                                <Card title="Total Staff" bordered={false}>
                                    {allStaff.length} Staff
                                </Card>
                            </Col>
                            <Col span={8}>
                                <Card title="Total Chauffeurs" bordered={false}>
                                    {allChauffeur.length} Chauffeurs
                                </Card>
                            </Col>

                        </Row>
                        <Row gutter={16} style={{ marginTop: '16px' }}>
                            <Col span={8}>
                                <Card title="Total Buses" bordered={false}>
                                    {buses.length} Buses
                                </Card>
                            </Col>
                            <Col span={8}>
                                <Card title="Active Reservations" bordered={false}>
                                    {activeReservations.length} Reservations
                                </Card>
                            </Col>
                            <Col span={8}>
                                <Card title="Canceled Reservations" bordered={false}>
                                    {cancelledReservations.length} Cancellations
                                </Card>
                            </Col>
                        </Row>
                    </div>
                );

            case 'students':
                const studentsColumns = [
                    { title: 'Registration Number', dataIndex: 'registrationNumber', key: 'registrationNumber' },
                    { title: 'Name', dataIndex: 'firstname', key: 'firstname' },
                    { title: 'Email', dataIndex: 'email', key: 'email' },
                    { title: 'faculty', dataIndex: 'faculty', key: 'faculty' },
                    { title: 'department', dataIndex: 'department', key: 'department' },
                    {
                        title: 'Action',
                        key: 'action',
                        render: (text, record) => (
                            <Popconfirm title="Are you sure delete this user?" onConfirm={() => this.deleteStudent(record.registrationNumber)}>
                                <Button type="primary" danger>Delete</Button>
                            </Popconfirm>
                        ),
                    },
                ];

                return <Table columns={studentsColumns} dataSource={allStudents} />;

            case 'staff':
                const staffColumns = [
                    { title: 'Staff Number', dataIndex: 'staffNumber', key: 'staffNumber' },
                    { title: 'Name', dataIndex: 'firstname', key: 'firstname' },
                    { title: 'Email', dataIndex: 'email', key: 'email' },
                    { title: 'Faculty', dataIndex: 'faculty', key: 'faculty' },
                    { title: 'Department', dataIndex: 'department', key: 'department' },
                    {
                        title: 'Action',
                        key: 'action',
                        render: (text, record) => (
                            <Popconfirm title="Are you sure delete this user?" onConfirm={() => this.deleteStaff(record.staffNumber)}>
                                <Button type="primary" danger>Delete</Button>
                            </Popconfirm>
                        ),
                    },
                ];

                return <Table columns={staffColumns} dataSource={allStaff} />;

            case 'chauffeurs':
                const chauffeursColumns = [
                    { title: 'Chauffeur Number', dataIndex: 'chauffeurNumber', key: 'chauffeurNumber' },
                    { title: 'Firstname', dataIndex: 'firstname', key: 'firstname' },
                    { title: 'Middlename', dataIndex: 'middlename', key: 'middlename' },
                    { title: 'Lastname', dataIndex: 'lastname', key: 'lastname' },
                    { title: 'Email', dataIndex: 'email', key: 'email' },
                    { title: 'Date of Birth', dataIndex: 'dateOfBirth', key: 'dateOfBirth' },
                    {
                        title: 'Action',
                        key: 'action',
                        render: (text, record) => (
                            <Popconfirm title="Are you sure delete this user?" onConfirm={() => this.deleteChauffeur(record.chauffeurNumber)}>
                                <Button type="primary" danger>Delete</Button>
                            </Popconfirm>
                        ),
                    },
                ];

                return <Table columns={chauffeursColumns} dataSource={allChauffeur} />;

            case 'buses':
                const busColumns = [
                    { title: 'Bus ID', dataIndex: 'busNumber', key: 'busNumber' },
                    { title: 'Campus Available', dataIndex: 'campusAvailable', key: 'campusAvailable' },
                    { title: 'Seats Available', dataIndex: 'vacancy', key: 'vacancy' },
                    {
                        title: 'Driver', key: 'chauffeur',
                        render: (_, record) => {
                            return (record?.chauffeur && record.chauffeur.length > 0)
                                ? "No"
                                : record.chauffeur.chauffeurNumber;
                        }
                    },
                    // {
                    //     title: 'Action',
                    //     key: 'action',
                    //     render: (text, record) => (
                    //             <Button type="primary"
                    //                     onClick={() =>
                    //                         this.editBus(record)}>Edit</Button>
                    //     )
                    //
                    // },
                ];

                return <Table columns={busColumns} dataSource={buses} />;

            case 'reservations':
                const reservationColumns = [
                    { title: 'Reservation ID', dataIndex: 'bookingId', key: 'bookingId' },
                    { title: 'Bus', key: 'buses',
                        render: (_, record) => {
                            return (record?.buses && record.buses.length > 0)
                                ? record.buses[0].busNumber
                                : 'No Bus';
                        }},
                    { title: 'User', key:'user',
                    render: (text, record) => {
                        const user = record.staff.length>0 ? record.staff[0].staffNumber
                            : record.students.length>0 ?
                                record.students[0].registrationNumber : 'Unknown'
                        return user;
                    }},
                    { title: 'Date', dataIndex: 'bookingDate', key: 'bookingDate' },
                    { title: 'Time', dataIndex: 'bookingTime', key: 'bookingTime' },
                ];

                return <Table columns={reservationColumns} dataSource={activeReservations} />;

            case 'payments':
                const paymentsColumns = [
                    { title: 'Payment ID', dataIndex: 'id', key: 'id' },
                    { title: 'Name', key: 'name', dataIndex: 'name'},
                    { title: 'User', key:'user',
                        render: (text, record) => {
                            const user = record.staff.length>0 ? record.staff[0].staffNumber
                                : record.students.length>0 ?
                                    record.students[0].registrationNumber : 'Unknown'
                            return user;
                        }},
                    { title: 'Amount', dataIndex: 'amount', key: 'amount' },
                    { title: 'Date', dataIndex: 'paymentDate', key: 'paymentDate' },
                    { title: 'Time', dataIndex: 'paymentTime', key: 'paymentTime' }
                ];
                return <Table columns={paymentsColumns} dataSource={allPayments} />;

            case 'logout':
                return <div><Logout /></div>
            default:
                return <div>Dashboard</div>;
        }
    };

    render() {

        const {modalVisible, busForm, allChauffeur} = this.state;

        return (
            <Layout style={{ minHeight: '100vh' }}>
                <Sider collapsible>
                    <div className="logo" style={{ padding: '16px', color: 'white', fontWeight: 'bold' }}>
                        Admin Dashboard
                    </div>
                    <Menu theme="dark" defaultSelectedKeys={['dashboard']} mode="inline" onClick={(e) => this.setState({ selectedKey: e.key })}>
                        <Menu.Item key="dashboard" icon={<DashboardOutlined />}>
                            Dashboard
                        </Menu.Item>
                        <SubMenu key="users" icon={<UserOutlined />} title="Users">
                            <Menu.Item key="students" icon={<UserOutlined />}>
                                Students
                            </Menu.Item>
                            <Menu.Item key="staff" icon={<UserOutlined />}>
                                Staff
                            </Menu.Item>
                            <Menu.Item key="chauffeurs" icon={<UserOutlined />}>
                                Chauffeurs
                            </Menu.Item>
                        </SubMenu>
                        <Menu.Item key="buses"
                                   icon={<CarOutlined />}
                            >
                            Buses
                        </Menu.Item>
                        <Menu.Item key="reservations"
                                   icon={<UserSwitchOutlined />}
                        >
                            Reservations
                        </Menu.Item>
                        <Menu.Item key="payments" icon={<HistoryOutlined />}>
                            Payments
                        </Menu.Item>
                        <Menu.Item key="logout" icon={<LogoutOutlined />}>
                            Logout
                        </Menu.Item>
                    </Menu>
                </Sider>
                <Layout className="site-layout">
                    <Header style={{ background: '#fff', padding: 0 }} />
                    <Content style={{ margin: '16px' }}>
                        {this.renderContent()}
                        <Modal title="Edit bus"
                        visible={modalVisible}
                        onOk={this.handleSaveBus}
                        onCancel={()=>this.setState({modalVisible: false})}
                        >
                            <Form>
                                <Form.Item label="busCapacity">
                                    <Input name="busCapacity" value={busForm.busCapacity}
                                    onChange={this.handleFormChange}
                                    ></Input>
                                </Form.Item>
                                <Form.Item label="vacancy">
                                    <Input name="vacancy" value={busForm.vacancy}
                                           onChange={this.handleFormChange}
                                    ></Input>
                                </Form.Item>
                                <Form.Item label="available">
                                    <select
                                        name="available"
                                        value={busForm.available}
                                           onChange={this.handleFormChange}
                                    >
                                        <option value="true">True</option>
                                        <option value="false">False</option>
                                    </select>
                                </Form.Item>
                                <Form.Item label="Campus Available">
                                    <select name="campusAvailable" value={busForm.campusAvailable}
                                            onChange={this.handleFormChange}
                                    >
                                        <option value="KONGO">KONGO</option>
                                        <option value="SAMARU">SAMARU</option>
                                    </select>
                                </Form.Item>
                                <Form.Item label="chauffeur">
                                    <select name="chauffeur" value={busForm.chauffeur}
                                            onChange={this.handleFormChange}
                                    >
                                        <option value="">Select Chauffeur</option>
                                        {allChauffeur.map((chauffeur) => (
                                            <option key={chauffeur.chauffeurNumber} value={chauffeur.chauffeurNumber}>
                                                {chauffeur.chauffeurNumber}
                                            </option>
                                            )
                                        )}
                                    </select>
                                </Form.Item>
                            </Form>

                        </Modal>
                    </Content>
                </Layout>
            </Layout>
        );
    }
}

export default AdminDashboard;
