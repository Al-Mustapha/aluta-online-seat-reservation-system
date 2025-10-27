import {useEffect, useState} from "react";
import {useNavigate, useParams} from "react-router-dom";
import {updateChauffeurAccount, viewChauffeurAccount} from "../Client";


const ChauffeurViewProfile = () => {

    const [message, setMessage] = useState();

    const [disabled, setDisabled] = useState(true);

    const {userId} = useParams();

    const navigator = useNavigate();

    const [chauffeur, setChauffeur] = useState({
        "firstname":"",
        "middlename":"",
        "lastname": "",
        "dateOfBirth": ""
    });

    const fetchChauffeur = () => {
        viewChauffeurAccount(userId)
            .then(data => setChauffeur(data.data))
    }


    useEffect(()=> {
        fetchChauffeur()
    },[])

    const enable = () => {
        setDisabled(false)
    }

    const updateProfile = () => {
        updateChauffeurAccount(userId, chauffeur)
            .then(data => {
                setMessage(data.data)
            })
    }

    return(
        <div align="center" style={{marginTop:'7%'}}>
            <div style={{padding:'100px'}}>
                <label style={{fontSize:'20pt', color:'blue'}}>Update Profile</label><br></br>
                <label style={{color:'green'}}>{message}</label><br></br>
                <input type="text" name="firstname" placeholder="Enter your firstname"
                       style={{width:'300px', height:'40px', margin:'5px'}}
                       value={chauffeur.firstname}
                       onChange={(e) => setChauffeur({...chauffeur, [e.target.name]: e.target.value})}
                       disabled={disabled}
                ></input><br></br>
                <input type="text" name="middlename" placeholder="Enter your middle name"
                       style={{width:'300px', height:'40px', margin:'5px'}}
                       value={chauffeur.middlename}
                       onChange={(e) => setChauffeur({...chauffeur, [e.target.name]: e.target.value})}
                       disabled={disabled}
                ></input><br></br>
                <input type="text" name="lastname" placeholder="Enter your lastname"
                       style={{width:'300px', height:'40px', margin:'5px'}}
                       value={chauffeur.lastname}
                       onChange={(e) => setChauffeur({...chauffeur, [e.target.name]: e.target.value})}
                       disabled={disabled}
                ></input><br></br>
                <input type="text" name="dateOfBirth" placeholder="Enter your date of birth"
                       style={{width:'300px', height:'40px', margin:'5px'}}
                       value={chauffeur.dateOfBirth}
                       onChange={(e) => setChauffeur({...chauffeur, [e.target.name]: e.target.value})}
                       disabled={disabled}
                ></input><br></br>

                <button name="login"
                        style={{width:'130px', height:'40px', margin:'5px', backgroundColor:'blue', color:'white', border:'none', borderRadius:'10px'}}
                        onClick={updateProfile}
                        disabled={disabled}
                >UPDATE</button>
                <button name="edit"
                        style={{width:'130px', height:'40px', margin:'5px', backgroundColor:'black', color:'white', border:'none', borderRadius:'10px'}}
                        onClick={enable}
                >EDIT</button>
            </div>
        </div>
    )
}
export default ChauffeurViewProfile;