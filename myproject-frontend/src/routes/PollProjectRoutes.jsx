import {Route, Routes} from "react-router";
import LoginPage from "../pages/LoginPage.jsx";
import PollsPage from "../pages/PollsPage.jsx";
import {useAuthContext} from "../context/AuthContextProvider.jsx";
import CreatedPollsPage from "../pages/CreatedPollsPage.jsx";
import CreatePollPage from "../pages/CreatePollPage.jsx";
import ParticipatePage from "../pages/ParticipatePage.jsx";
import ResultsPage from "../pages/ResultsPage.jsx";

import PollDetailPage from "../pages/PollDetailPage.jsx";
export default function PollRoutes() {
    const { auth } = useAuthContext();

    if (!auth.loggedIn) {
        return <LoginPage/>;
    }

    return <Routes>
        <Route path="login" element={<LoginPage/>}/>
        <Route path="polls" element={<PollsPage/>}/>
        <Route path="polls/created" element={<CreatedPollsPage/>}/>
        <Route path="polls/create" element={<CreatePollPage/>}/>
        <Route path="participate/:pollId" element={<ParticipatePage/>}/>
        <Route path="polls/:pollId/results" element={<ResultsPage/>}/>

        <Route path="polls/:pollId" element={<PollDetailPage/>}/>


    </Routes>;
}