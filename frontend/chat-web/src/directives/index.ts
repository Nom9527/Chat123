import { App, Directive } from "vue";
import permission from "./modules/buttons";

const directivesList: { [key: string]: Directive } = {
    permission,
};

const directives = {
    install: function (app: App<Element>) {
        Object.keys(directivesList).forEach(key => {
            app.directive(key, directivesList[key]);
        });
    }
};

export default directives;
