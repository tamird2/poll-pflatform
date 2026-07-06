import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import {BrowserRouter} from "react-router";
import AuthContextProvider from "./context/AuthContextProvider.jsx";
import ErrorContextProvider from "./context/ErrorContextProvider.jsx";
import PollProjectFrontend from './PollProjectFrontend.jsx'

createRoot(document).render(
    <StrictMode>
        <AuthContextProvider>
            <ErrorContextProvider>
                <BrowserRouter>
                    <PollProjectFrontend/>
                </BrowserRouter>
            </ErrorContextProvider>
        </AuthContextProvider>
    </StrictMode>);