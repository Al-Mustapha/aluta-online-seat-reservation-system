import React, {useState} from 'react';
import { Form, Input, Button, Checkbox, Typography } from 'antd';
import {Link, useNavigate} from 'react-router-dom';
import { UserOutlined, LockOutlined } from '@ant-design/icons';
import {authenticate} from "./Client";

const { Title } = Typography;

const Login = () => {

    const navigate = useNavigate();

    const [message, setMessage] = useState("");

    const [user, setUser] = useState(
        {
            "username":"",
            "password":""
        }
    );

    const [claims, setClaims] = useState({
        sub: "",
        userId: "",
        role: null,
        Authorization: null,
        authorities: null,
        exp: null,
        iat: null
    });

    const login = () => {
        authenticate(user)
            .then(data => {
                localStorage.setItem("token", data.data.token)
                localStorage.setItem("userId", data.data.userId)
                localStorage.setItem("role", data.data.role)

                var userId = localStorage.getItem("userId");
                if (data.status == 200) {
                    var username = user.username;
                    if (localStorage.getItem("role")=='STUDENT') {
                        navigate("/student/" + userId)
                    }
                    else if (localStorage.getItem("role")=='STAFF') {
                        navigate("/staff/" + userId)
                    }
                    else if (localStorage.getItem("role")=='CHAUFFEUR') {
                        navigate("/chauffeur/" + userId)
                    }
                    else if (localStorage.getItem("role")=='ADMIN') {
                        navigate("/admin/adminDashboard/" + userId)
                    }

                }
            })
            .catch(error => setMessage("Invalid Username or Password"));
    }

    const styles = {
        container: {
            display: 'flex',
            justifyContent: 'center',
            alignItems: 'center',
            height: '100vh',
            backgroundColor: '#f0f2f5',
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
        forgotLink: {
            float: 'right',
        },
        signupLink: {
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

    return (
        <div style={styles.container}>
            <div style={styles.formWrapper}>
                <Title level={2} style={styles.title}>Login</Title>
                <label style={{color:'red'}}>{message}</label><br></br><br></br>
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

                <br></br>
                <br></br>
                        {/*<Link style={styles.forgotLink} to="/forgot-password">*/}
                        {/*    Forgot password?*/}
                        {/*</Link>*/}

                        <Button type="primary" htmlType="submit" style={styles.button}
                        onClick={login}
                        >
                            Log in
                        </Button><br></br>
                        <div style={styles.signupLink}>
                            Or register now! as |<Link to="/staff/signup"> Staff </Link>|<Link to="/student/signup"> Student </Link>
                        </div>
            </div>
        </div>
    );
};

export default Login;
