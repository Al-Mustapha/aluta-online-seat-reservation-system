
const Logout = () => {

        localStorage.clear();
        document.cookie='myCookie=; path=/; expires=Thu, 01 Jan 1970 GMT ';
        window.location.href="/login"
}

export default Logout;