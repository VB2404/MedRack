import PropTypes from "prop-types";
import { Upload } from "lucide-react";

const UploadButton = ({ uploading, disabled, onClick }) => {
  return (
    <button
      onClick={onClick}
      disabled={disabled || uploading}
      className="bg-blue-600 text-white px-8 py-3 rounded-lg hover:bg-blue-700 transition-colors disabled:bg-gray-400 disabled:cursor-not-allowed flex items-center space-x-2 mx-auto"
    >
      {uploading ? (
        <>
          
          <div className="animate-spin rounded-full h-4 w-4 border-2 border-white border-t-transparent"></div>
          
          <span>Uploading...</span>
        </>
      ) : (
        
        <>
      
          <Upload className="h-4 w-4" />
          
          <span>Upload</span>
        </>
      )}
    </button>
  );
};

UploadButton.propTypes = {
  uploading: PropTypes.bool.isRequired,
  disabled: PropTypes.bool,
  onClick: PropTypes.func
};

export default UploadButton;
