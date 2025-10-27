import './App.css';

import {BrowserRouter, Route, Routes} from "react-router-dom";

import Login from "./Components/Login";
import SignUp from "./Components/Student/SignUp";
import LandingPage from "./Components/Student/LandingPage";
import AvailableBuses from "./Components/Bus/AvailableBuses";
import ViewBusDetails from "./Components/Bus/ViewBusDetails";
import StaffSignup from "./Components/Staff/StaffSignup";
import Payment from "./Components/Bus/Payment";
import StudentBookings from "./Components/Student/StudentBookings";
import ViewStudentBookingDetails from "./Components/Student/ViewStudentBookingDetails";
import StaffBookings from "./Components/Staff/StaffBookings";
import ViewStaffBookingDetails from "./Components/Staff/ViewStaffBookingDetails";
import StudentPayments from "./Components/Student/StudentPayments";
import StaffPayments from "./Components/Staff/StaffPayments";
import AdminDashboard from "./Components/Admin/AdminDashboard";
import ChauffeurSignup from "./Components/Chauffeur/ChauffeurSignup";
import ChauffeurLandingPage from "./Components/Chauffeur/ChauffeurLandingPage";
import ChauffeurViewProfile from "./Components/Chauffeur/ChauffeurViewProfile";
import ChauffeurViewReservations from "./Components/Chauffeur/ChauffeurViewReservations";
import ChauffeurViewBookingDetails from "./Components/Chauffeur/ChauffeurViewBookingDetails";
import AddAdmin from "./Components/Admin/AddAdmin";


function Root(){

    return (
        <div>
            <Routes>
                <Route path="/login" element={<Login/>}></Route>
                <Route index element={<Login/>}></Route>
                <Route path="/student/signup" element={<SignUp/>}></Route>
                <Route path="/student/:userId" element={<LandingPage />}></Route>
                <Route path="/student/viewBookings/:userId" element={<StudentBookings />}></Route>
                <Route path="/student/viewBookingDetails/:bookingId" element={<ViewStudentBookingDetails />}></Route>
                <Route path="/student/viewPayments/:userId" element={<StudentPayments />}></Route>
                {/*<Route path="/student/viewPaymentDetails/:id" element={<ViewStud />}></Route>*/}

                // STAFF
                <Route path="/staff/signup" element={<StaffSignup/>}></Route>
                <Route path="/staff/:userId" element={<LandingPage />}></Route>
                <Route path="/staff/viewBookings/:userId" element={<StaffBookings />}></Route>
                <Route path="/staff/viewBookingDetails/:bookingId" element={<ViewStaffBookingDetails />}></Route>
                <Route path="/staff/viewPayments/:userId" element={<StaffPayments />}></Route>

                //CHAUFFEUR
                <Route path="/chauffeur/signup" element={<ChauffeurSignup/>}></Route>
                <Route path="/chauffeur/:userId" element={<ChauffeurLandingPage/>}></Route>
                <Route path="/chauffeur/viewProfile/:userId" element={<ChauffeurViewProfile/>}></Route>
                <Route path="/chauffeur/viewReservations" element={<ChauffeurViewReservations/>}></Route>
                <Route path="/chauffeur/viewBookingDetails/:bookingId" element={<ChauffeurViewBookingDetails/>}></Route>


                <Route path="/availableBuses" element={<AvailableBuses />}></Route>
                <Route path="/bus/payForBooking/:bookingId" element={<Payment />}></Route>
                <Route path="/bus/viewBusDetails/:busNumber" element={<ViewBusDetails />}></Route>

                <Route path="/admin/adminDashboard/:userId" element={<AdminDashboard />}></Route>
                <Route path="/admin/signup" element={<AddAdmin />}></Route>
            </Routes>
        </div>
    )
};

function App() {
    return (
        <div className="App">
            <BrowserRouter>
                <Root/>
            </BrowserRouter>
        </div>
    );
}
export default App;