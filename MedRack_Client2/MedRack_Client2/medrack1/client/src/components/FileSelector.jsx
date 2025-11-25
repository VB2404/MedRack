
import PropTypes from "prop-types";
import { FileText } from "lucide-react";

const FileSelector = ({ selectedFile, onFileSelect, formatFileSize }) => {
  return (
    <div className="mb-4 text-center">
      <input
        id="fileInput"
        type="file"
        onChange={onFileSelect}
        className="hidden"
      />
      <label
        htmlFor="fileInput"
        className="cursor-pointer bg-purple-600 text-white px-6 py-3 rounded-lg hover:bg-purple-700 transition-colors inline-block"
      >
        Choose File
      </label>

      {selectedFile && (
        <div className="mt-4 p-4 bg-gray-50 rounded-lg">
          <div className="flex items-center justify-center space-x-2 text-gray-700">
            <FileText className="h-5 w-5" />
            <span className="font-medium">{selectedFile.name}</span>
            <span className="text-sm text-gray-500">
              ({formatFileSize(selectedFile.size)})
            </span>
          </div>
        </div>
      )}
    </div>
  );
};

FileSelector.propTypes = {
  selectedFile: PropTypes.shape({
    name: PropTypes.string.isRequired,
    size: PropTypes.number.isRequired,
  }),
  onFileSelect: PropTypes.func.isRequired,
  formatFileSize: PropTypes.func.isRequired,
};

export default FileSelector;
