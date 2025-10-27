import {Button, Typography} from "antd";
import {viewAvailableBuses} from "../Client";
import {useEffect, useState} from "react";
import {useNavigate} from "react-router-dom";

const AvailableBuses = () => {

    const {Title} = Typography;

    const navigate = useNavigate();

    const [myBus, setMyBus] = useState([]);
    let samaruBuses = [];
    let kongoBuses = [];

    const [bus, setBus] = useState(
        {
            "busNumber":"",
            "busCapacity":"",
            "available":"",
            "campusAvailable":""
        }
    );

    const viewBuses = () => {
        viewAvailableBuses()
            .then(data => {
                setMyBus(data.data)
                console.log(data)
            })
            .catch(error => console.log(error))
    }

    useEffect(()=> {
        viewBuses()
    },[])

    const viewBusDetails = (busNumber) => {
        navigate("/bus/viewBusDetails/" + busNumber)
    }

    myBus.forEach((bus) => {
        if (bus.campusAvailable=="SAMARU") {
            samaruBuses.push(bus)
        }
        else if (bus.campusAvailable=="KONGO") {
            kongoBuses.push(bus)
        }
    })

    console.log(samaruBuses)

    return(
        <>
            <Title style={{color:'green'}}>AVAILABLE BUSES</Title>
            <h2>SAMARU</h2>
            <div style={{display:'flex', flexWrap:'wrap', }}>
            {samaruBuses.map((samBus, index)=>
                <div key={index} style={{margin:'20px'}} onClick={()=> viewBusDetails(samBus.busNumber)}>
                    <img src="/images/bus.png" style={{width:'230px', height:'150px'}}/>
                    <p>{samBus.busNumber}</p>
                </div>
            )}
            </div>
            <br></br>

            <h2>KONGO</h2>
            <div style={{display:'flex', flexWrap:'wrap'}}>
                {kongoBuses.map((bus, index)=>
                    <div key={index} style={{margin:'20px'}} onClick={()=> viewBusDetails(bus.busNumber)}>
                        <img src="/images/bus.png" style={{width:'230px', height:'150px'}}/>
                        <p>{bus.busNumber}</p>
                    </div>
                )}
            </div>
        </>
    )
}
export default AvailableBuses;