import React, {useState} from 'react';
import {Button, Typography } from 'antd';
import { Link } from 'react-router-dom';
import {createChauffeurAccount, createStaffAccount} from "../Client";

const { Title } = Typography;

const StaffSignup = () => {

    const [message, setMessage] = useState("");

    const [user, setUser] = useState({
        "chauffeurNumber":"",
        "firstname": "",
        "middlename": "",
        "lastname": "",
        "dateOfBirth": "",
        "email": "",
        "username": "",
        "password": "",
        "confirmPassword": ""
    });

    const styles = {
        container: {
            display: 'flex',
            justifyContent: 'center',
            alignItems: 'center',
            height: '100vh',
            backgroundColor: '#f0f2f5',
            marginTop: '200px'
        },
        formWrapper: {
            width: '300px',
            padding: '40px',
            backgroundColor: 'white',
            borderRadius: '8px',
            boxShadow: '0 4px 12px rgba(0, 0, 0, 0.1)',
        },
        form: {
            maxWidth: '300px',
        },
        button: {
            width: '100%',
        },
        loginLink: {
            textAlign: 'center',
            marginTop: '10px',
        },
        title: {
            textAlign: 'center',
        },
        input: {
            width:'300px',
            height: '30px',
        }
    };


    const createAccount = () => {
        createChauffeurAccount(user)
            .then(data => setMessage(data.data))
            .catch(error => console.log(error))
    }


    return (
        <div style={styles.container}>
            <div style={styles.formWrapper}>
                <Title level={2} style={styles.title}>Sign Up</Title>
                <label>{message}</label><br></br>
                <input type="text"
                       name="chauffeurNumber"
                       placeholder="Enter your Chauffeur number"
                       onChange={(e) => setUser({...user, [e.target.name]: e.target.value})}
                       value={user.chauffeurNumber}
                       style={styles.input}
                />
                <br></br> <br></br>
                <input type="text"
                       name="firstname"
                       placeholder="Enter your firstname"
                       onChange={(e) => setUser({...user, [e.target.name]: e.target.value})}
                       value={user.firstname}
                       style={styles.input}
                />
                <br></br> <br></br>
                <input type="text"
                       name="middlename"
                       placeholder="Enter your middlename"
                       onChange={(e) => setUser({...user, [e.target.name]: e.target.value})}
                       value={user.middlename}
                       style={styles.input}
                />
                <br></br> <br></br>
                <input type="text"
                       name="lastname"
                       placeholder="Enter your lastname"
                       onChange={(e) => setUser({...user, [e.target.name]: e.target.value})}
                       value={user.lastname}
                       style={styles.input}
                />
                <br></br> <br></br>
                <input type="text"
                       name="dateOfBirth"
                       placeholder="Enter your date of birth"
                       onChange={(e) => setUser({...user, [e.target.name]: e.target.value})}
                       value={user.dateOfBirth}
                       style={styles.input}
                />
                <br></br> <br></br>
                <input type="text"
                       name="email"
                       placeholder="Enter your email"
                       onChange={(e) => setUser({...user, [e.target.name]: e.target.value})}
                       value={user.email}
                       style={styles.input}
                />
                <br></br> <br></br>
                <input type="text"
                       name="username"
                       placeholder="Enter your username"
                       onChange={(e) => setUser({...user, [e.target.name]: e.target.value})}
                       value={user.username}
                       style={styles.input}
                />
                <br></br> <br></br>
                <input type="password"
                       name="password"
                       placeholder="Enter your password"
                       onChange={(e) => setUser({...user, [e.target.name]: e.target.value})}
                       value={user.password}
                       style={styles.input}
                />
                <br></br> <br></br>
                <input type="password"
                       name="confirmPassword"
                       placeholder="Confirm your password"
                       onChange={(e) => setUser({...user, [e.target.name]: e.target.value})}
                       value={user.confirmPassword}
                       style={styles.input}
                />

                <br></br> <br></br>
                <Button type="primary" htmlType="submit" style={styles.button}
                        onClick={createAccount}
                >
                    Sign Up
                </Button>
                <div style={styles.loginLink}>
                    Already have an account? <Link to="/login">Log in</Link>
                </div>
            </div>
        </div>
    );
};

export default StaffSignup;
