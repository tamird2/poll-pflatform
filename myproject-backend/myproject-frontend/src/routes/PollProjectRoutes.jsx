import {Route, Routes} from "react-router";
import SchoolsPage from "../pages/SchoolsPage.jsx";
import MenuPage from "../pages/MenuPage.jsx";
import DishesPage from "../pages/DishesPage.jsx";
import UsersPage from "../pages/UsersPage.jsx";
import LoginPage from "../pages/LoginPage.jsx";
import {useAuthContext} from "../context/AuthContextProvider.jsx";
import {useSchoolIdContext} from "../context/SchoolIdContextProvider.jsx";

export default function MensaRoutes() {
    const { auth } = useAuthContext();
    const { schoolId } = useSchoolIdContext();

    if (!auth.loggedIn) {
        return <LoginPage/>;
    } else if (schoolId === undefined) {
        return <SchoolsPage/>;
    }

    return <Routes>
        <Route index path={"schools"} element={<SchoolsPage/>}/>
        <Route path={"menu/:day"} element={<MenuPage/>}/>
        <Route path={"dishes"} element={<DishesPage/>}/>
        <Route path={"users"} element={<UsersPage/>}/>
        <Route path={"login"} element={<LoginPage/>}/>
    </Routes>;
}