import React, {useState} from 'react';
import { Form, Input, Button, Typography } from 'antd';
import { Link } from 'react-router-dom';
import { UserOutlined, LockOutlined, MailOutlined } from '@ant-design/icons';

const { Title } = Typography;

const AddBus = () => {

    const [bus, setBus] = useState({
        "busCapacity":"",
        "vacancy":"",
        "available":false,
        "campusAvailable":"",
        "chauffeur": []
    });

    const onFinish = (values) => {
        console.log('Success:', values);
    };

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
        loginLink: {
            textAlign: 'center',
            marginTop: '10px',
        },
        title: {
            textAlign: 'center',
        },
    };

    return (
        <div style={styles.container}>
            <div style={styles.formWrapper}>
                <Title level={2} style={styles.title}>Sign Up</Title>
                <Form
                    name="signup"
                    onFinish={onFinish}
                    style={styles.form}
                >
                    <Form.Item
                        name="username"
                        rules={[{ required: true, message: 'Please input your Username!' }]}
                    >
                        <Input
                            prefix={<UserOutlined className="site-form-item-icon" />}
                            placeholder="Username"
                        />
                    </Form.Item>

                    <Form.Item
                        name="email"
                        rules={[{ required: true, message: 'Please input your Email!' }]}
                    >
                        <Input
                            prefix={<MailOutlined className="site-form-item-icon" />}
                            type="email"
                            placeholder="Email"
                        />
                    </Form.Item>

                    <Form.Item
                        name="password"
                        rules={[{ required: true, message: 'Please input your Password!' }]}
                    >
                        <Input.Password
                            prefix={<LockOutlined className="site-form-item-icon" />}
                            type="password"
                            placeholder="Password"
                        />
                    </Form.Item>

                    <Form.Item>
                        <Button type="primary" htmlType="submit" style={styles.button}>
                            Sign Up
                        </Button>
                        <div style={styles.loginLink}>
                            Already have an account? <Link to="/login">Log in</Link>
                        </div>
                    </Form.Item>
                </Form>
            </div>
        </div>
    );
};

export default AddBus;
