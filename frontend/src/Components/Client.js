import axios from "axios";


const getAuthHeaders = () => {
    const token = localStorage.getItem("token");
    return token ? { Authorization: `Bearer ${token}` } : {};
}

export const createStudentAccount = (student) =>
    axios.post("http://localhost:8080/student/v1/createAccount", student)

export const createAdminAccount = (admin) =>
    axios.post("http://localhost:8080/admin/v1/createAccount", admin)

export const createStaffAccount = (staff) =>
    axios.post("http://localhost:8080/staff/v1/createAccount", staff)

export const createChauffeurAccount = (chauffeur) =>
    axios.post("http://localhost:8080/chauffeur/v1/createAccount", chauffeur)

export const viewChauffeurAccount = (chauffeurNumber) =>
    axios.get("http://localhost:8080/chauffeur/v1/viewProfile/" + chauffeurNumber)

export const updateChauffeurAccount = (chauffeurNumber, chauffeur) =>
    axios.put("http://localhost:8080/chauffeur/v1/editProfile/" + chauffeurNumber, chauffeur)


// Bus
export const addBus = (student) =>
    axios.post("http://localhost:8080/student/v1/createAccount", student)

export const viewAvailableBuses = () =>
    axios.get("http://localhost:8080/bus/v1/viewAvailableBuses");

export const viewSelectedBusDetails = (busNumber) =>
    axios.get("http://localhost:8080/bus/v1/viewBus/" + busNumber);

export const bookABus = (busNumber) =>
    axios.post("http://localhost:8080/booking/bookABus/" + busNumber, {}, {
        headers: getAuthHeaders()
    });

export const editBus = (busNumber, Bus) =>
    axios.put("http://localhost:8080/bus/v1/editBus/" + busNumber, Bus,{
        headers: getAuthHeaders()
    });

export const findActiveBookings = () =>
    axios.get("http://localhost:8080/booking/findActiveBookings", {
        headers: getAuthHeaders()
    });

export const chauffeurFindActiveBookings = () =>
    axios.get("http://localhost:8080/booking/chauffeurFindActiveBookings", {
        headers: getAuthHeaders()
    });

export const findCancelledBookings = () =>
    axios.get("http://localhost:8080/booking/findCancelledBookings", {
        headers: getAuthHeaders()
    });

export const viewAllBuses = () =>
    axios.get("http://localhost:8080/bus/v1/viewAllBuses", {
        headers: getAuthHeaders()
    });

export const findStudentBookings = (userId) =>
    axios.get("http://localhost:8080/booking/viewStudentBookings/" + userId, {
        headers: getAuthHeaders()
    });
export const findStaffBookings = (userId) =>
    axios.get("http://localhost:8080/booking/viewStaffBookings/" + userId, {
        headers: getAuthHeaders()
    });

export const findPayments = () =>
    axios.get("http://localhost:8080/bookingPayment/findAllPayments", {
        headers: getAuthHeaders()
    });

export const payForBooking = (bookingId) =>
    axios.post("http://localhost:8080/bookingPayment/pay/" + bookingId, {}, {
        headers: getAuthHeaders()
    });

export const authenticate = (userRequest) =>
    axios.post("http://localhost:8080/user/authenticate", userRequest);


export const viewSelectedBookingDetails = (bookingId) =>
    axios.get("http://localhost:8080/booking/viewBookingDetails/" + bookingId);


export const viewStudentPayments = (student) =>
    axios.get("http://localhost:8080/bookingPayment/viewStudentPayments/" + student);

export const viewStaffPayments = (staff) =>
    axios.get("http://localhost:8080/bookingPayment/viewStaffPayments/" + staff);

export const deletePaymentById = (id) =>
    axios.delete("http://localhost:8080/bookingPayment/deletePayment/" + id, {
        headers: getAuthHeaders()
    });

export const deleteBookingById = (bookingId) =>
    axios.delete("http://localhost:8080/booking/deleteBookingById/" + bookingId, {
        headers: getAuthHeaders()
    });


export const deleteStudentByRegistrationNumber = (registrationNumber) =>
    axios.delete("http://localhost:8080/student/v1/deleteProfile/" + registrationNumber, {
        headers: getAuthHeaders()
    });

export const deleteStaffByStaffNumber = (staffNumber) =>
    axios.delete("http://localhost:8080/staff/v1/deleteProfile/" + staffNumber, {
        headers: getAuthHeaders()
    });

export const deleteChauffeurByChauffeurNumber = (chauffeurNumber) =>
    axios.delete("http://localhost:8080/chauffeur/v1/deleteProfile/" + chauffeurNumber, {
        headers: getAuthHeaders()
    });


export const findAllStudents = () =>
    axios.get("http://localhost:8080/student/v1/findAllStudents", {
        headers: getAuthHeaders()
    });

export const findAllStaff = () =>
    axios.get("http://localhost:8080/staff/v1/findAllStaff", {
        headers: getAuthHeaders()
    });

export const findAllChauffeur = () =>
    axios.get("http://localhost:8080/chauffeur/v1/findAllChauffeur", {
        headers: getAuthHeaders()
    });


