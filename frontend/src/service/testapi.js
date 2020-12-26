import axios from 'axios';

const COURSE_API_URL = 'http://localhost:8080';

class testapi {
    retrievedata(){
        return axios.get(`${COURSE_API_URL}/`);
    }
}

export default new testapi()